package org.pranjal.flightapp.service.impl;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.pranjal.flightapp.entity.Flight;
import org.pranjal.flightapp.exception.FlightNotFoundException;
import org.pranjal.flightapp.exception.InvalidSourceOrDestinationException;
import org.pranjal.flightapp.repository.FlightRepository;

import java.util.Optional;

import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class FlightServiceTest {

    @Mock
    private FlightRepository flightRepository;

    @InjectMocks
    private FlightService flightService;


    @Test
    public void save_ThrowsInvalidSourceAndDestinationException(){
        Flight flight = Flight.builder().id(1L)
                .carrier("AirIndia")
                .source("Nagpur")
                .destination("Nagpur")
                .cost(4500)
                .build();

        Assertions.assertThrowsExactly(InvalidSourceOrDestinationException.class, ()->{
            flightService.save(flight);
        });
    }

    @Test
    public void findByCode_ThrowsFlightNotFoundException(){
        when(flightRepository.findById(anyLong())).thenReturn(Optional.empty());

        Assertions.assertThrowsExactly(FlightNotFoundException.class,
                ()->{
                    flightService.findByCode(anyLong());
                });
    }
}