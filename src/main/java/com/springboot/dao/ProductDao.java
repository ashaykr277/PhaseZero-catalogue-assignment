package com.springboot.dao;


import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.springboot.entity.Product;
import com.springboot.repository.ProductRepository;

@Repository
public class ProductDao {

    private final ProductRepository repo;

    public ProductDao(ProductRepository repo) {
        this.repo = repo;
    }

    public Product save(Product product) {
        return repo.save(product);
    }

    public Optional<Product> findById(Long id) {
        return repo.findById(id);
    }

    public boolean existsByPartNumber(String partNumber) {
        return repo.existsByPartNumber(partNumber);
    }

    public Optional<Product> findByPartNumber(String partNumber) {
        return repo.findByPartNumber(partNumber);
    }

    public List<Product> findAll() {
        return repo.findAll();
    }

    public List<Product> searchByName(String name) {
        return repo.findByPartNameContainingIgnoreCase(name);
    }

    public List<Product> filterByCategory(String category) {
        return repo.findByCategoryIgnoreCase(category);
    }

    public List<Product> sortByPriceAsc() {
        return repo.findAllByOrderByPriceAsc();
    }
}