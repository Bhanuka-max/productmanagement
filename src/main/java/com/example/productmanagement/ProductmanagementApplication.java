package com.example.productmanagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan("com.example.productmanagement.model")
@EnableJpaRepositories("com.example.productmanagement.repository")

public class ProductmanagementApplication {
    public static void main(String[] args) {
        SpringApplication.run(ProductmanagementApplication.class, args);
    }
}