package com.Dairy.assist.service.impl;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.Dairy.assist.dto.ApiResponse;
import com.Dairy.assist.dto.FeedConfigRequest;
import com.Dairy.assist.entity.FeedAnalytics;
import com.Dairy.assist.entity.FeedConfiguration;
import com.Dairy.assist.entity.FeedReorder;
import com.Dairy.assist.entity.ReorderStatus;
import com.Dairy.assist.repository.FeedAnalyticsRepository;
import com.Dairy.assist.repository.FeedConfigurationRepository;
import com.Dairy.assist.repository.FeedReorderRepository;

@Service
@Transactional
public class AdminFeedService {

    @Autowired
    private FeedConfigurationRepository configRepository;

    @Autowired
    private FeedAnalyticsRepository analyticsRepository;

    @Autowired
    private FeedReorderRepository reorderRepository;

    public ApiResponse<FeedConfiguration> getCurrentConfig() {
        FeedConfiguration config = configRepository.findTopByOrderByLastUpdatedDesc();
        if (config == null) {
            return ApiResponse.success("No config found, returning default", new FeedConfiguration()); 
        }
        return ApiResponse.success("Current feed configuration", config);
    }

    public ApiResponse<FeedConfiguration> saveConfig(FeedConfigRequest request) {
        FeedConfiguration config = configRepository.findTopByOrderByLastUpdatedDesc();
        if (config == null) {
            config = new FeedConfiguration();
        }
        config.setTotalAnimals(request.getTotalAnimals());
        config.setFeedPerAnimal(request.getFeedPerAnimal());
        config.setTotalStock(request.getTotalStock());
        config.setThresholdLimit(request.getThresholdLimit());
        config.setLastUpdated(LocalDateTime.now());
        configRepository.save(config);
        return ApiResponse.success("Feed configuration saved", config);
    }

    public ApiResponse<FeedConfiguration> updateConfig(Long configId, FeedConfigRequest request) {
        FeedConfiguration config = configRepository.findById(configId).orElse(null);
        if (config == null) {
            return ApiResponse.error("Configuration not found");
        }
        config.setTotalAnimals(request.getTotalAnimals());
        config.setFeedPerAnimal(request.getFeedPerAnimal());
        config.setTotalStock(request.getTotalStock());
        config.setThresholdLimit(request.getThresholdLimit());
        config.setLastUpdated(LocalDateTime.now());
        configRepository.save(config);
        return ApiResponse.success("Feed configuration updated", config);
    }

    public ApiResponse<String> resetFeedCycle() {
        analyticsRepository.deleteAll();
        reorderRepository.deleteAll();
        return ApiResponse.success("Feed cycle reset successfully", null);
    }

    public ApiResponse<List<FeedAnalytics>> getAnalytics() {
        List<FeedAnalytics> list = analyticsRepository.findAllByOrderByDateDesc();
        return ApiResponse.success("Feed analytics", list);
    }

    public ApiResponse<FeedAnalytics> getLatestPrediction() {
        FeedAnalytics latest = analyticsRepository.findTopByOrderByDateDesc();
        if (latest == null) {
            return ApiResponse.success("No prediction data available", null);
        }
        return ApiResponse.success("Latest prediction", latest);
    }

    public ApiResponse<List<FeedReorder>> getReorders() {
        List<FeedReorder> list = reorderRepository.findAllByOrderByRequestDateDesc();
        return ApiResponse.success("Feed reorders", list);
    }

    public ApiResponse<String> updateReorderStatus(Long reorderId, ReorderStatus status) {
        FeedReorder reorder = reorderRepository.findById(reorderId).orElse(null);
        if (reorder == null) {
            return ApiResponse.error("Reorder not found");
        }
        reorder.setStatus(status);
        reorder.setAdminActionDate(LocalDateTime.now());
        reorderRepository.save(reorder);
        return ApiResponse.success("Reorder status updated", null);
    }

    public ApiResponse<Map<String, Object>> getFeedSummary() {
        Map<String, Object> data = new HashMap<>();

        FeedConfiguration config = configRepository.findTopByOrderByLastUpdatedDesc();
        FeedAnalytics latest = analyticsRepository.findTopByOrderByDateDesc();

        if (config != null) {
            data.put("totalAnimals", config.getTotalAnimals());
        }

        if (latest != null) {
            data.put("dailyFeedUsage", latest.getDailyConsumption());
            if (latest.getPredictedDepletionDate() != null) {
                long remainingDays = LocalDate.now().until(latest.getPredictedDepletionDate()).getDays();
                data.put("remainingFeedDays", remainingDays);
            }
        }

        boolean hasAlert = reorderRepository.findAllByOrderByRequestDateDesc()
                .stream()
                .anyMatch(r -> r.getStatus() == ReorderStatus.GENERATED);
        data.put("reorderAlert", hasAlert);

        return ApiResponse.success("Feed summary", data);
    }
}