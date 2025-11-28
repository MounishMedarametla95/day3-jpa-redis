package com.practice.day3_jpa_redis.repository;

import com.practice.day3_jpa_redis.entity.Passenger;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PassengerRepo extends JpaRepository<Passenger,Long> {

    List<Passenger> findByLastName(String lastName);
    List<Passenger> findByTierAndActiveTrue(Integer tier);

}
