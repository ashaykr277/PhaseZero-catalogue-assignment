package com.springboot.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springboot.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

    // Business key uniqueness
    boolean existsByPartNumber(String partNumber);

    Optional<Product> findByPartNumber(String partNumber);

    // Search by partName (case-insensitive)
    List<Product> findByPartNameContainingIgnoreCase(String partName);

    // Filter by category
    List<Product> findByCategoryIgnoreCase(String category);

    // Sort by price ASC
    List<Product> findAllByOrderByPriceAsc();
}