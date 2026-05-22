package com.example.booking_agent.controller;

import com.example.booking_agent.dto.MockFlightInfo;
import com.example.booking_agent.dto.MockHotelInfo;
import com.example.booking_agent.dto.MockWeatherInfo;
import com.example.booking_agent.service.MockExternalDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/mock-provider")
public class MockProviderController {

    @Autowired
    private MockExternalDataService dataService;

    @GetMapping("/flights")
    public List<MockFlightInfo> getFlights(@RequestParam String destination, @RequestParam String date) {
        return dataService.searchFlights(destination, date);
    }

    @GetMapping("/hotels")
    public List<MockHotelInfo> getHotels(@RequestParam String location) {
        return dataService.searchHotels(location);
    }

    @GetMapping("/weather")
    public MockWeatherInfo getWeather(@RequestParam String city) {
        return dataService.getWeather(city);
    }
}
