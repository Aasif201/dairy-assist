package com.Dairy.assist.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "feed_analytics")
public class FeedAnalytics {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long logId;

    @Column(nullable = false)
    private LocalDate date;

    @Column(nullable = false)
    private Double dailyConsumption;

    @Column(nullable = false)
    private Double remainingStock;

    private LocalDate predictedDepletionDate;

    public Long getLogId() { return logId; }
    public void setLogId(Long logId) { this.logId = logId; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public Double getDailyConsumption() { return dailyConsumption; }
    public void setDailyConsumption(Double dailyConsumption) { this.dailyConsumption = dailyConsumption; }
    public Double getRemainingStock() { return remainingStock; }
    public void setRemainingStock(Double remainingStock) { this.remainingStock = remainingStock; }
    public LocalDate getPredictedDepletionDate() { return predictedDepletionDate; }
    public void setPredictedDepletionDate(LocalDate predictedDepletionDate) { this.predictedDepletionDate = predictedDepletionDate; }
}