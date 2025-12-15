package com.example.flights.service;

import com.example.flights.model.Flight;
import com.example.flights.repository.FlightRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class FlightService {

    private final FlightRepository repo;

    public FlightService(FlightRepository repo) {
        this.repo = repo;
    }

    // Implement the method to get flights above a certain price
    public List<Flight> getFlightsAbovePrice(double price) {
        return repo.findAll()
                .stream()
                .filter(f -> f.getPrice() > price)
                .collect(Collectors.toList());
    }

    // Alternative/generic method name for callers
    public List<Flight> getFlightsGreaterThan(double price) {
        return getFlightsAbovePrice(price);
    }

    public Flight getLowestPrice(String origin, String destination) {
        return repo.findAll()
                .stream()
                .filter(f -> origin.equals(f.getOrigin()) && destination.equals(f.getDestination()))
                .min(Comparator.comparingDouble(Flight::getPrice))
                .orElse(null);
    }

    public Flight getFlightByDeparture(String time) {
        return repo.findAll()
                .stream()
                .filter(f -> time.equals(f.getDepartureTime()))
                .findFirst()
                .orElse(null);
    }

    public Double getPriceToJFK() {
        return repo.findAll()
                .stream()
                .filter(f -> "JFK".equals(f.getDestination()))
                .map(Flight::getPrice)
                .min(Double::compareTo)
                .orElse(null);
    }
}


