package com.personalProject.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDate;

@Entity
public class PeriodCycle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Use LocalDate so we can easily calculate differences
    private LocalDate startDate;

    private LocalDate endDate;

    private String spotting;    // e.g. "none", "light", "medium", "heavy"
    private String color;       // e.g. "pink", "red", "brown"
    private String intensity;   // e.g. "mild", "moderate", "severe" (pain)
    private int padsChanged;    // number of pads

    public PeriodCycle() {}

    public PeriodCycle(LocalDate startDate, String spotting, String color, String intensity, int padsChanged) {
        this.startDate = startDate;
        this.spotting = spotting;
        this.color = color;
        this.intensity = intensity;
        this.padsChanged = padsChanged;
    }

    // --- Getters & setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }

    public String getSpotting() { return spotting; }
    public void setSpotting(String spotting) { this.spotting = spotting; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public String getIntensity() { return intensity; }
    public void setIntensity(String intensity) { this.intensity = intensity; }

    public int getPadsChanged() { return padsChanged; }
    public void setPadsChanged(int padsChanged) { this.padsChanged = padsChanged; }
}


