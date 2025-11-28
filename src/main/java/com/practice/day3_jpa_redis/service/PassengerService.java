package com.practice.day3_jpa_redis.service;

import com.practice.day3_jpa_redis.entity.Passenger;
import com.practice.day3_jpa_redis.repository.PassengerRepo;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class PassengerService {

    private final PassengerRepo repo;

    public PassengerService(PassengerRepo repository) {
        this.repo = repository;
    }

    public Passenger insertPassenger(Passenger passenger){
        return repo.save(passenger);
    }

    @Cacheable(value = "passengers", key = "#id")
    @Transactional(readOnly = true)
    public Passenger getPassengerById(long id) {
        System.out.println("!!!----Hitting DB for id : "+id);
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Passnger not found with id : " +id));
    }

    @Transactional(readOnly = true)
    public List<Passenger> getAllPassengers() {
        return repo.findAll();
    }

    @Transactional(readOnly = true)
    public List<Passenger> getByTierAndActiveTrue(Integer tier) {
        return repo.findByTierAndActiveTrue(tier);
    }

    @CachePut(value = "passengers", key = "#id")
    public Passenger updatePassenger(Long id, Passenger updatePassenger) {
        Passenger passenger = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Passnger not found with id : " +id));

        passenger.setFirstName(updatePassenger.getFirstName());
        passenger.setLastName(updatePassenger.getLastName());
        passenger.setEmail(updatePassenger.getEmail());
        passenger.setTier(updatePassenger.getTier());
        passenger.setActive(updatePassenger.isActive());

        Passenger saved = repo.save(passenger);
        System.out.println("!-------- Updated DB for id = " + id);
        return saved;
    }

    @CacheEvict(value = "passengers", key = "#id")
    public void deletePassengerById(long id){
        if(!repo.existsById(id)){
            throw new RuntimeException("Passenger not found to delete for id : " +id);
        }
        repo.deleteById(id);
        System.out.println("!!!!!-----Deleted from DB and evicted cache for id = " + id);
    }

    @CacheEvict(value = "passengers", allEntries = true)
    public void evictAllCache() {
        System.out.println("!!!!----evicted all passenger caches");
    }

}
