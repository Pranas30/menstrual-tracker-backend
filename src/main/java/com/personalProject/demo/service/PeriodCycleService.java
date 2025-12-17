package com.personalProject.demo.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.personalProject.demo.dto.CycleAnalysisDto;
import com.personalProject.demo.model.PeriodCycle;
import com.personalProject.demo.repository.PeriodCycleRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class PeriodCycleService {

    private final PeriodCycleRepository repository;
    private final WebClient geminiWebClient;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Value("${gemini.api.key}")
    private String geminiApiKey;

    public PeriodCycleService(PeriodCycleRepository repository, WebClient.Builder webClientBuilder) {
        this.repository = repository;
        this.geminiWebClient = webClientBuilder.baseUrl("https://generativelanguage.googleapis.com").build();
    }

    // Create a new cycle
    public PeriodCycle createCycle(PeriodCycle cycle) {
        return repository.save(cycle);
    }

    // Get all cycles
    public List<PeriodCycle> getAllCycles() {
        return repository.findAll();
    }

    // Get one cycle by ID
    public Optional<PeriodCycle> getCycleById(Long id) {
        return repository.findById(id);
    }

    // Update a cycle
    public PeriodCycle updateCycle(Long id, PeriodCycle updatedCycle) {
        return repository.findById(id)
                .map(existing -> {
                    existing.setStartDate(updatedCycle.getStartDate());
                    existing.setEndDate(updatedCycle.getEndDate());
                    return repository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Cycle not found with id " + id));
    }

    // Delete a cycle
    public void deleteCycle(Long id) {
        repository.deleteById(id);
    }

    // Predict next period based on average cycle length
    public LocalDate predictNextPeriod() {
        List<PeriodCycle> cycles = repository.findAll(Sort.by("startDate"));
        if (cycles.size() < 2) return null; // not enough data to predict

        long totalDays = 0;
        for (int i = 1; i < cycles.size(); i++) {
            long days = java.time.temporal.ChronoUnit.DAYS.between(
                    cycles.get(i - 1).getStartDate(), cycles.get(i).getStartDate());
            totalDays += days;
        }

        long avgCycleLength = totalDays / (cycles.size() - 1);
        PeriodCycle last = cycles.get(cycles.size() - 1);
        return last.getStartDate().plusDays(avgCycleLength);
    }

    // AI analysis for a specific cycle entry
    public String analyzeCycle(CycleAnalysisDto cycleData) {
        try {
            // Build the prompt for a bullet-point formatted analysis
            String prompt = String.format(
                    "Analyze a period cycle with the following characteristics:\n" +
                            "Start date: %s\n" +
                            "Flow intensity: %s\n" +
                            "Color: %s\n" +
                            "Number of pads used per day: %d\n" +
                            "Duration: %d days\n\n" +
                            "IMPORTANT: Format your response ONLY as a bullet point list. Each insight should be on a new line starting with a bullet point (•) or dash (-).\n\n" +
                            "DO NOT use paragraphs. DO NOT use bold headings with **. DO NOT write long sentences.\n\n" +
                            "Provide SHORT bullet points covering:\n" +
                            "• Overall cycle assessment\n" +
                            "• Flow intensity indication\n" +
                            "• Color analysis\n" +
                            "• Pad usage feedback\n" +
                            "• Duration assessment\n" +
                            "• Health recommendations\n\n" +
                            "Example format:\n" +
                            "• Your flow intensity is heavy with 5 pads per day\n" +
                            "• Pinkish color may indicate lighter bleeding or cervical fluid\n" +
                            "• 3-day duration is shorter than average\n\n" +
                            "Now provide the analysis in this exact bullet point format:",
                    cycleData.getDate(), cycleData.getFlow(), cycleData.getColor(), cycleData.getPadsUsed(), cycleData.getDuration()
            );

            // Construct the request body as a Map
            Map<String, List<Map<String, Object>>> requestBody = Map.of(
                    "contents", List.of(
                            Map.of("parts", List.of(
                                    Map.of("text", prompt)
                            ))
                    )
            );

            // Make the API call to the Gemini model
            String response = geminiWebClient.post()
                    .uri(uriBuilder -> uriBuilder.path("/v1beta/models/gemini-2.5-flash-preview-05-20:generateContent")
                            .queryParam("key", geminiApiKey)
                            .build())
                    .bodyValue(requestBody)
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();

            // Parse the JSON response and extract the summary
            JsonNode root = objectMapper.readTree(response);
            JsonNode textNode = root.path("candidates").path(0).path("content").path("parts").path(0).path("text");

            if (textNode != null && textNode.isTextual()) {
                return textNode.asText();
            } else {
                return "Failed to get a valid summary from the AI.";
            }

        } catch (Exception e) {
            System.err.println("Error calling Gemini API: " + e.getMessage());
            return "An error occurred while generating the summary.";
        }
    }
}