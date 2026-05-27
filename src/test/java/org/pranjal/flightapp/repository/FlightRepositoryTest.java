package org.pranjal.flightapp.repository;

import org.junit.jupiter.api.*;
import org.pranjal.flightapp.entity.Flight;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import java.util.List;
import java.util.Optional;


@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class FlightRepositoryTest {

    @Autowired
    private FlightRepository flightRepository;


    @Test
    @Order(1)
    void save() {
        Flight f1 = Flight.builder()
                .id(1L)
                .carrier("AirIndia")
                .cost(5000)
                .source("Nagpur")
                .destination("Mumbai")
                .build();

        Flight f2 = Flight.builder()
                .id(2L)
                .carrier("Indigo")
                .cost(6000)
                .source("Pune")
                .destination("Mumbai")
                .build();

        Flight f = flightRepository.save(f1);
        flightRepository.save(f2);

        Assertions.assertNotNull(f);
    }

    @Test
    @Order(2)
    public void findById_AssertNotNull(){
        Optional<Flight> f =  flightRepository.findById(1L);
        Assertions.assertTrue(f.isPresent());
        Assertions.assertEquals(1, f.get().getId());
    }

    @Test
    @Order(4)
    public void findByRoute_Success(){
        List<Flight> fs = flightRepository.findBySourceAndDestination("Nagpur", "Mumbai");
        Assertions.assertNotNull(fs);
        Assertions.assertEquals("Nagpur", fs.get(0).getSource());
        Assertions.assertEquals("Mumbai", fs.get(0).getDestination());
    }

    @Test
    @Order(5)
    public void findByPriceRange(){
        List<Flight> fs = flightRepository.findByCostBetween(4000, 5500);

        Assertions.assertNotNull(fs);
        Assertions.assertTrue(fs.get(0).getCost() > 4000 && fs.get(0).getCost() < 5500);
    }
}