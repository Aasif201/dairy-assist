package com.Dairy.assist.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        String folderName = "uploads";
        Path uploadDir = Paths.get(folderName);

        try {
            if (!Files.exists(uploadDir)) {
                Files.createDirectories(uploadDir);
                System.out.println("📁 Created 'uploads' directory at: " + uploadDir.toAbsolutePath());
            }
        } catch (IOException e) {
            System.err.println("❌ Could not create uploads directory: " + e.getMessage());
        }

        String uploadPath = uploadDir.toAbsolutePath().toUri().toString();
        
        System.out.println("--------------------------------------------------");
        System.out.println("SERVING IMAGES FROM: " + uploadPath);
        System.out.println("--------------------------------------------------");

        registry.addResourceHandler("/uploads/**")
                .addResourceLocations(uploadPath);

        registry.addResourceHandler("/assets/**")
                .addResourceLocations("classpath:/static/assets/");
    }
}