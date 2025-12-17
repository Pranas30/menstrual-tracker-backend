package com.personalProject.demo.dto;

public class CycleAnalysisDto {
    private String date;
    private String flow;
    private String color;
    private int padsUsed;
    private int duration;

    // Default constructor is needed for JSON deserialization
    public CycleAnalysisDto() {}

    // Getters and Setters for all fields
    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getFlow() {
        return flow;
    }

    public void setFlow(String flow) {
        this.flow = flow;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getPadsUsed() {
        return padsUsed;
    }

    public void setPadsUsed(int padsUsed) {
        this.padsUsed = padsUsed;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }
}
