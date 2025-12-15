package com.example.flights.repository;

import com.example.flights.model.Flight;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
@Transactional
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class FlightRepositoryTest {

    @Autowired
    private FlightRepository repository;

    @Test
    void saveAndFindByMethods_workAsExpected() {
        // clear any preloaded data (e.g. src/main/resources/data.sql)
        repository.deleteAll();

        Flight f1 = new Flight();
        f1.setOrigin("DFW");
        f1.setDestination("ORD");
        f1.setFlightNumber(100);
        f1.setPrice(40.0);
        f1.setDepartureTime("08:00");

        Flight f2 = new Flight();
        f2.setOrigin("DFW");
        f2.setDestination("JFK");
        f2.setFlightNumber(200);
        f2.setPrice(120.0);
        f2.setDepartureTime("09:00");

        repository.save(f1);
        repository.save(f2);

        // ensure they are saved
        List<Flight> all = repository.findAll();
        assertEquals(2, all.size());

        // findByOriginAndDestination
        List<Flight> dfwOrd = repository.findByOriginAndDestination("DFW", "ORD");
        assertEquals(1, dfwOrd.size());
        assertEquals("ORD", dfwOrd.get(0).getDestination());

        // findByDepartureTime
        Flight dep = repository.findByDepartureTime("09:00");
        assertNotNull(dep);
        assertEquals("JFK", dep.getDestination());

        // findByDestination
        List<Flight> toJfk = repository.findByDestination("JFK");
        assertEquals(1, toJfk.size());

        // verify price filtering via repository results
        assertTrue(repository.findAll().stream().anyMatch(f -> f.getPrice() > 100.0));
    }
}
