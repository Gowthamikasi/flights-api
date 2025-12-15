package com.example.flights.service;

import com.example.flights.model.Flight;
import com.example.flights.repository.FlightRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

public class FlightServiceTest {

    private FlightRepository repo;
    private FlightService service;

    @BeforeEach
    void setUp() {
        repo = Mockito.mock(FlightRepository.class);
        service = new FlightService(repo);
    }

    @Test
    void getFlightsAbovePrice_filtersCorrectly() {
        Flight a = new Flight(); a.setPrice(50.0);
        Flight b = new Flight(); b.setPrice(20.0);
        when(repo.findAll()).thenReturn(List.of(a,b));

        var result = service.getFlightsAbovePrice(30.0);
        assertEquals(1, result.size());
        assertEquals(50.0, result.get(0).getPrice());
    }

    @Test
    void getLowestPrice_returnsMinOrNull() {
        Flight f1 = new Flight(); f1.setOrigin("A"); f1.setDestination("B"); f1.setPrice(100);
        Flight f2 = new Flight(); f2.setOrigin("A"); f2.setDestination("B"); f2.setPrice(80);
        Flight f3 = new Flight(); f3.setOrigin("X"); f3.setDestination("Y"); f3.setPrice(10);
        when(repo.findAll()).thenReturn(List.of(f1,f2,f3));

        Flight lowest = service.getLowestPrice("A","B");
        assertNotNull(lowest);
        assertEquals(80.0, lowest.getPrice());

        Flight none = service.getLowestPrice("NO","MATCH");
        assertNull(none);
    }

    @Test
    void getFlightByDeparture_findsFirstOrNull() {
        Flight f1 = new Flight(); f1.setDepartureTime("09:00");
        Flight f2 = new Flight(); f2.setDepartureTime("14:30");
        when(repo.findAll()).thenReturn(List.of(f1,f2));

        assertEquals(f2, service.getFlightByDeparture("14:30"));
        assertNull(service.getFlightByDeparture("00:00"));
    }

    @Test
    void getPriceToJFK_returnsMinPriceOrNull() {
        Flight f1 = new Flight(); f1.setDestination("JFK"); f1.setPrice(200.0);
        Flight f2 = new Flight(); f2.setDestination("JFK"); f2.setPrice(150.0);
        Flight f3 = new Flight(); f3.setDestination("LAX"); f3.setPrice(50.0);
        when(repo.findAll()).thenReturn(List.of(f1,f2,f3));

        Double p = service.getPriceToJFK();
        assertNotNull(p);
        assertEquals(150.0, p);

        when(repo.findAll()).thenReturn(List.of());
        assertNull(service.getPriceToJFK());
    }
}
