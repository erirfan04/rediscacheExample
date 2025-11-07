package com.example.rediscahcewithboot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class RediscahcewithbootApplication {

	public static void main(String[] args) {
		SpringApplication.run(RediscahcewithbootApplication.class, args);
	}

}
