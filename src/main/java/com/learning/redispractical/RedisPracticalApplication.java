package com.learning.redispractical;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class RedisPracticalApplication {

	public static void main(String[] args) {
		SpringApplication.run(RedisPracticalApplication.class, args);
		System.out.println("Redis Practical Application is running...");
	}

}
