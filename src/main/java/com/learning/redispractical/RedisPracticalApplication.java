package com.learning.redispractical;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class RedisPracticalApplication {

	public static void main(String[] args) {
		SpringApplication.run(RedisPracticalApplication.class, args);
		System.out.println("Redis Practical Application is running...");
	}

}
