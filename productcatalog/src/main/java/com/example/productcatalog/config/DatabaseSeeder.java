package com.example.productcatalog.config;

import com.example.productcatalog.model.Category;
import com.example.productcatalog.model.Product;
import com.example.productcatalog.repository.CategoryRepository;
import com.example.productcatalog.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
public class DatabaseSeeder implements CommandLineRunner {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    @Override
    public void run(String... args) {

        if (categoryRepository.count() == 0) {

            Category electronics = categoryRepository.save(
                    new Category(null, "Electronics"));

            Category fashion = categoryRepository.save(
                    new Category(null, "Fashion"));

            productRepository.save(new Product(null, "iPhone 15",
                    "Apple phone",
                    new BigDecimal("80000"),
                    electronics));

            productRepository.save(new Product(null, "Samsung S24",
                    "Android phone",
                    new BigDecimal("70000"),
                    electronics));

            productRepository.save(new Product(null, "Laptop",
                    "Gaming laptop",
                    new BigDecimal("120000"),
                    electronics));

            productRepository.save(new Product(null, "T-Shirt",
                    "Cotton t-shirt",
                    new BigDecimal("999"),
                    fashion));

            productRepository.save(new Product(null, "Jeans",
                    "Denim jeans",
                    new BigDecimal("1999"),
                    fashion));

            System.out.println("Database seeded successfully!");
        }
    }
}
