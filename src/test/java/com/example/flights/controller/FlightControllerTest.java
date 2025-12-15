package com.example.flights.controller;

import com.example.flights.model.Flight;
import com.example.flights.service.FlightService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;

import java.util.List;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

public class FlightControllerTest {

    private MockMvc mvc;
    private FlightService service;

    @BeforeEach
    void setup() {
        service = Mockito.mock(FlightService.class);
        FlightController controller = new FlightController(service);

        LocalValidatorFactoryBean validator = new LocalValidatorFactoryBean();
        validator.afterPropertiesSet();

        org.springframework.validation.beanvalidation.MethodValidationPostProcessor mvp = new org.springframework.validation.beanvalidation.MethodValidationPostProcessor();
        mvp.setValidator(validator);
        mvp.afterPropertiesSet();

        Object proxy = mvp.postProcessAfterInitialization(controller, "flightController");

        mvc = MockMvcBuilders.standaloneSetup(proxy)
            .setControllerAdvice(new GlobalExceptionHandler())
            .setValidator(validator)
            .build();
    }

    @Test
    void getFlightsAbovePrice_valid_returnsList() throws Exception {
        Flight f = new Flight();
        f.setId(1L);
        f.setOrigin("DFW");
        f.setDestination("ORD");
        f.setFlightNumber(101);
        f.setPrice(45.0);
        f.setDepartureTime("08:00");

        when(service.getFlightsAbovePrice(10.0)).thenReturn(List.of(f));

        mvc.perform(get("/api/flights/above-price").param("price", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].origin").value("DFW"));
    }

    @Test
    void getFlightsAbovePrice_invalidPrice_returns400() throws Exception {
        mvc.perform(get("/api/flights/above-price").param("price", "0"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$['getFlightsAbovePrice.price']").value("must be greater than 0"));
    }

    @Test
    void getByDeparture_invalidFormat_returns400() throws Exception {
        mvc.perform(get("/api/flights/by-departure").param("time", "invalid"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$['getByDeparture.time']").value("must be in HH:mm format"));
    }

    @Test
    void getByDeparture_validFormat_notFound() throws Exception {
        when(service.getFlightByDeparture("14:30")).thenReturn(null);

        mvc.perform(get("/api/flights/by-departure").param("time", "14:30"))
                .andExpect(status().isNotFound());
    }

    @Test
    void getLowestPrice_valid_returnsFlight() throws Exception {
        Flight f = new Flight();
        f.setId(10L);
        f.setOrigin("DFW");
        f.setDestination("JFK");
        f.setFlightNumber(999);
        f.setPrice(120.0);
        f.setDepartureTime("09:00");

        when(service.getLowestPrice("DFW", "JFK")).thenReturn(f);

        mvc.perform(get("/api/flights/lowest").param("origin", "DFW").param("destination", "JFK"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.destination").value("JFK"))
                .andExpect(jsonPath("$.price").value(120.0));
    }

    @Test
    void getLowestPrice_notFound_returns404() throws Exception {
        when(service.getLowestPrice("A","B")).thenReturn(null);

        mvc.perform(get("/api/flights/lowest").param("origin", "A").param("destination", "B"))
                .andExpect(status().isNotFound());
    }

    @Test
    void getPriceToJFK_valid_returnsPrice() throws Exception {
        when(service.getPriceToJFK()).thenReturn(55.5);

        mvc.perform(get("/api/flights/to-jfk"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").value(55.5));
    }

    @Test
    void getPriceToJFK_noContent_returns204() throws Exception {
        when(service.getPriceToJFK()).thenReturn(null);

        mvc.perform(get("/api/flights/to-jfk"))
                .andExpect(status().isNoContent());
    }
}
