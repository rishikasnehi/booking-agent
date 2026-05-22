package com.example.booking_agent.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MockWeatherInfo {

    private String city;
    private double temperatureCelsius;
    private String condition;
    private int humidity;
}
