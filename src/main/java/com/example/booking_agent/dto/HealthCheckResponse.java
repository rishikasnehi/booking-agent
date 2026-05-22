package com.example.booking_agent.dto;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class HealthCheckResponse {
    
    private String status;
    private String database;
    private String message;
}

    