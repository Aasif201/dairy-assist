package com.Dairy.assist.repository;

import com.Dairy.assist.entity.FeedAnalytics;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FeedAnalyticsRepository extends JpaRepository<FeedAnalytics, Long> {
    
    List<FeedAnalytics> findAllByOrderByDateDesc();

    FeedAnalytics findTopByOrderByDateDesc();
}