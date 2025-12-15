
package com.example.flights.controller;

import java.util.List;

import com.example.flights.model.Flight;
import com.example.flights.service.FlightService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Pattern;

@RestController
@RequestMapping("/api/flights")
@Validated
public class FlightController {

    private final FlightService service;

    public FlightController(FlightService service) {
        this.service = service;
    }

    @GetMapping("/lowest")
    public ResponseEntity<Flight> getLowestPrice(
            @RequestParam @NotBlank String origin,
            @RequestParam @NotBlank String destination
    ) {
        Flight flight = service.getLowestPrice(origin, destination);
        return flight == null ? ResponseEntity.status(HttpStatus.NOT_FOUND).build() : ResponseEntity.ok(flight);
    }

    @GetMapping("/by-departure")
    public ResponseEntity<Flight> getByDeparture(@RequestParam @NotBlank @Pattern(regexp="^\\d{2}:\\d{2}$", message="must be in HH:mm format") String time) {
        Flight flight = service.getFlightByDeparture(time);
        return flight == null ? ResponseEntity.status(HttpStatus.NOT_FOUND).build() : ResponseEntity.ok(flight);
    }

    @GetMapping("/to-jfk")
    public ResponseEntity<Double> getPriceToJFK() {
        Double price = service.getPriceToJFK();
        return price == null ? ResponseEntity.noContent().build() : ResponseEntity.ok(price);
    }

//create a REST endpoint to return all flights with price greater than a given value

    @GetMapping("/above-price")
    public ResponseEntity<List<Flight>> getFlightsAbovePrice(@RequestParam @Positive double price) {
        List<Flight> flights = service.getFlightsAbovePrice(price);
        return (flights == null || flights.isEmpty()) ? ResponseEntity.noContent().build() : ResponseEntity.ok(flights);
    }

    
}