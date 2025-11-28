package com.practice.day3_jpa_redis;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class Day3JpaRedisApplication {

	public static void main(String[] args) {
        SpringApplication.run(Day3JpaRedisApplication.class, args);
	}

}
