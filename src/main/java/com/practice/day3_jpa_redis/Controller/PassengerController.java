package com.practice.day3_jpa_redis.Controller;

import com.practice.day3_jpa_redis.entity.Passenger;
import com.practice.day3_jpa_redis.service.PassengerService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/passengers")
public class PassengerController {
    private final PassengerService passengerService;

    public PassengerController(PassengerService passengerService) {
        this.passengerService = passengerService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Passenger createPassenger(@RequestBody Passenger passenger){
        return passengerService.insertPassenger(passenger);
    }

    @GetMapping("/{id}")
    public Passenger getPassengerById(@PathVariable Long id) {
        return passengerService.getPassengerById(id);
    }

    @GetMapping
    public List<Passenger> getAllPassengers() {
        return passengerService.getAllPassengers();
    }

    @GetMapping("/tier/{tier}")
    public List<Passenger> getByTier(@PathVariable Integer tier) {
        return passengerService.getByTierAndActiveTrue(tier);
    }

    @PutMapping("/{id}")
    public Passenger updatePassengerById(@PathVariable Long id, @RequestBody Passenger updatedPassenger) {
        return passengerService.updatePassenger(id, updatedPassenger);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletePassenger(@PathVariable Long id){
        passengerService.deletePassengerById(id);
    }
}
