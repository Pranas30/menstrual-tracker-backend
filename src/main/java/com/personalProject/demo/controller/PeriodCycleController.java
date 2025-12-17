package com.personalProject.demo.controller;

import com.personalProject.demo.dto.CycleAnalysisDto;
import com.personalProject.demo.model.PeriodCycle;
import com.personalProject.demo.service.PeriodCycleService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/cycles")
@CrossOrigin(origins = "*") // Allows all origins to access this controller
public class PeriodCycleController {

    private final PeriodCycleService service;

    public PeriodCycleController(PeriodCycleService service) {
        this.service = service;
    }

    // AI Analysis Endpoint - this should be listed before the /{id} endpoint
    @PostMapping("/analyze")
    public ResponseEntity<Map<String, String>> analyze(@RequestBody CycleAnalysisDto cycleData) {
        String summary = service.analyzeCycle(cycleData);
        return ResponseEntity.ok(Map.of("summary", summary));
    }

    @PostMapping
    public ResponseEntity<PeriodCycle> create(@RequestBody PeriodCycle cycle) {
        PeriodCycle saved = service.createCycle(cycle);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PeriodCycle> getOne(@PathVariable Long id) {
        return service.getCycleById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<PeriodCycle> getAll() {
        return service.getAllCycles();
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody PeriodCycle updated) {
        try {
            PeriodCycle saved = service.updateCycle(id, updated);
            return ResponseEntity.ok(saved);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteCycle(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/predict-next")
    public ResponseEntity<?> predictNext() {
        LocalDate next = service.predictNextPeriod();
        if (next == null) {
            return ResponseEntity.ok(Map.of("message", "no cycles recorded yet"));
        }
        return ResponseEntity.ok(Map.of("nextPeriod", next.toString()));
    }
}
