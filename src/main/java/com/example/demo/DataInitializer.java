package com.example.demo;

import com.example.demo.model.Product;
import com.example.demo.repository.ProductRepository;
import com.example.demo.service.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner init(ProductRepository productRepository, UserService userService) {
        return args -> {
            if (productRepository.count() == 0) {
                productRepository.save(new Product("Demo Phone", "A demo phone for the showcase", 199.99));
                productRepository.save(new Product("Demo Headphones", "Comfortable headphones", 39.99));
            }

            // create a demo user (username: demo / password: demo)
            try {
                userService.register("demo", "demo");
            } catch (Exception ignored) {}
        };
    }
}

