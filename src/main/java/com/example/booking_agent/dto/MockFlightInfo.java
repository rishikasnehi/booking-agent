package com.example.booking_agent.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MockFlightInfo {

    private String flightNumber;
    private String airline;
    private String departureTime;
    private String arrivalTime;
    private double price;
}
