package org.pranjal.flightapp.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.pranjal.flightapp.entity.Flight;
import org.pranjal.flightapp.service.FlightService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/flights")
@RequiredArgsConstructor
public class FlightController {

    private final FlightService flightService;

    @PostMapping
    public ResponseEntity<Flight> saveFlight(@RequestBody @Valid Flight flight) {
        return new ResponseEntity<>(flightService.save(flight), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Flight>> findAll() {
        return new ResponseEntity<>(flightService.findAll(), HttpStatus.OK);
    }

    @GetMapping("/flight/{code}")
    public ResponseEntity<Flight> findByCode(@PathVariable long code) {
        return new ResponseEntity<>(flightService.findByCode(code), HttpStatus.FOUND);
    }

    @GetMapping("/carrier/{carrier}")
    public ResponseEntity<List<Flight>> findByCarrier(@PathVariable String carrier) {
        return new ResponseEntity<>(flightService.findByCarrier(carrier), HttpStatus.OK);
    }

    @GetMapping("/route")
    public ResponseEntity<List<Flight>> findByRoute(@RequestParam("source") String source,
                                                    @RequestParam("destination") String destination) {
        return new ResponseEntity<>(flightService.findByRoute(source, destination), HttpStatus.OK);
    }

    @GetMapping("/price")
    public ResponseEntity<List<Flight>> findByPrice(@RequestParam("min") double min,
                                                    @RequestParam("max") double max) {
        return new ResponseEntity<>(flightService.findByPriceRange(min, max), HttpStatus.OK);
    }

    @DeleteMapping
    public ResponseEntity<String> deleteByCode(@RequestParam("code") long code) {
        flightService.deleteByCode(code);
        return new ResponseEntity<>("Flight Deleted.", HttpStatus.NO_CONTENT);
    }
}
