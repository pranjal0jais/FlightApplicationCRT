package org.pranjal.flightapp.service.impl;

import lombok.RequiredArgsConstructor;
import org.pranjal.flightapp.entity.Flight;
import org.pranjal.flightapp.exception.FlightNotFoundException;
import org.pranjal.flightapp.exception.InvalidSourceOrDestinationException;
import org.pranjal.flightapp.repository.FlightRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FlightService implements org.pranjal.flightapp.service.FlightService {

    private final FlightRepository flightRepository;

    @Override
    public Flight save(Flight flight) {
        if(flight.getDestination().equals(flight.getSource())){
            throw new InvalidSourceOrDestinationException("Destination and Source cannot be same");
        }
        return flightRepository.save(flight);
    }

    @Override
    public Flight findByCode(long id) {
        return flightRepository.findById(id).orElseThrow(
                ()-> new FlightNotFoundException("Flight with code: " + id + " not found")
        );
    }

    @Override
    public List<Flight> findByCarrier(String carrier) {
        return flightRepository.findByCarrier(carrier);
    }

    @Override
    public List<Flight> findByRoute(String source, String destination) {
        return flightRepository.findBySourceAndDestination(source, destination);
    }

    @Override
    public List<Flight> findByPriceRange(double min, double max) {
        return flightRepository.findByCostBetween(min, max);
    }

    @Override
    public List<Flight> findAll() {
        return flightRepository.findAll();
    }

    @Override
    public void deleteByCode(long id) {
        flightRepository.deleteById(id);
    }
}
