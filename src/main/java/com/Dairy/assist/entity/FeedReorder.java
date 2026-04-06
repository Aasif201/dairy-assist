package com.Dairy.assist.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "feed_reorders")
public class FeedReorder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long reorderId;

    private LocalDateTime requestDate = LocalDateTime.now();

    @Column(nullable = false)
    private Double quantityRequested;

    @Enumerated(EnumType.STRING)
    private ReorderStatus status = ReorderStatus.GENERATED;

    private LocalDateTime adminActionDate;

    public Long getReorderId() { return reorderId; }
    public void setReorderId(Long reorderId) { this.reorderId = reorderId; }
    public LocalDateTime getRequestDate() { return requestDate; }
    public void setRequestDate(LocalDateTime requestDate) { this.requestDate = requestDate; }
    public Double getQuantityRequested() { return quantityRequested; }
    public void setQuantityRequested(Double quantityRequested) { this.quantityRequested = quantityRequested; }
    public ReorderStatus getStatus() { return status; }
    public void setStatus(ReorderStatus status) { this.status = status; }
    public LocalDateTime getAdminActionDate() { return adminActionDate; }
    public void setAdminActionDate(LocalDateTime adminActionDate) { this.adminActionDate = adminActionDate; }
}