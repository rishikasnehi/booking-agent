package com.example.booking_agent.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MockHotelInfo {
    private String hotelName;
    private String location;
    private double rating;
    private double pricePerNight;
    private boolean isAvailable;
}
