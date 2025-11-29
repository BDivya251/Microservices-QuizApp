package com.practise1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
@EntityScan(basePackages = "com.practise1.model")
@EnableJpaRepositories(basePackages = "com.practise1.repository")
public class Microservice12QuizServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(Microservice12QuizServiceApplication.class, args);
	}

}
