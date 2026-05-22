package com.example.booking_agent.service;

import com.example.booking_agent.dto.MockFlightInfo;
import com.example.booking_agent.dto.MockHotelInfo;
import com.example.booking_agent.dto.MockWeatherInfo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MockExternalDataService {

    // Simulates an external Third-Party Flight Search API
    public List<MockFlightInfo> searchFlights(String destination, String date) {
        List<MockFlightInfo> inventory = new ArrayList<>();
        inventory.add(new MockFlightInfo("AI-202", "Air India", "06:00 AM", "08:30 AM", 5500.0));
        inventory.add(new MockFlightInfo("6E-504", "IndiGo", "11:15 AM", "01:45 PM", 4200.0));
        inventory.add(new MockFlightInfo("QP-112", "Akasa Air", "08:45 PM", "11:15 PM", 3900.0));
        
        // Dynamically adjust price variations for presentation realism
        if (destination.equalsIgnoreCase("Goa") || destination.equalsIgnoreCase("Mumbai")) {
            inventory.forEach(f -> f.setPrice(f.getPrice() + 1200.0));
        }
        return inventory;
    }

    // Simulates an external Hotel Booking Aggregator Engine (like Booking.com)
    public List<MockHotelInfo> searchHotels(String location) {
        List<MockHotelInfo> inventory = new ArrayList<>();
        inventory.add(new MockHotelInfo("Taj Palace", location, 4.9, 12000.0, true));
        inventory.add(new MockHotelInfo("Ginger Hotel", location, 4.1, 3500.0, true));
        inventory.add(new MockHotelInfo("Ibis Retreat", location, 4.3, 5200.0, true));
        
        return inventory;
    }

    // Simulates a weather telemetry service (like OpenWeatherMap)
    public MockWeatherInfo getWeather(String city) {
        if (city.equalsIgnoreCase("Goa")) {
            return new MockWeatherInfo("Goa", 31.5, "Sunny beach weather", 75);
        } else if (city.equalsIgnoreCase("Mumbai")) {
            return new MockWeatherInfo("Mumbai", 29.0, "Partly Cloudy", 80);
        }
        return new MockWeatherInfo(city, 24.0, "Clear Sky", 55);
    }
}
