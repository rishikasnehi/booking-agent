package com.example.booking_agent.controller;

import com.example.booking_agent.dto.HealthCheckResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class HealthCheckController {

    @Autowired
    private MongoTemplate mongoTemplate;

    @GetMapping("/health")
    public ResponseEntity<HealthCheckResponse> checkHealth() {
        try {
            // Ping MongoDB by executing a lightweight command
            mongoTemplate.getDb().runCommand(new org.bson.Document("ping", 1));
            
            HealthCheckResponse response = new HealthCheckResponse(
                "UP", 
                "CONNECTED", 
                "Application is healthy and talking to local MongoDB Compass!"
            );
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            HealthCheckResponse response = new HealthCheckResponse(
                "DOWN", 
                "DISCONNECTED", 
                "Database error: " + e.getMessage()
            );
            return ResponseEntity.status(500).body(response);
        }
    }
}
