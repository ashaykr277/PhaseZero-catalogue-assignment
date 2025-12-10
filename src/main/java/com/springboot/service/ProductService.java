package com.springboot.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.springboot.dao.ProductDao;
import com.springboot.dto.ProductRequest;
import com.springboot.entity.Product;
import com.springboot.exception.BadRequestException;
import com.springboot.exception.DuplicateResourceException;

import lombok.RequiredArgsConstructor;

@Service
public class ProductService {

    private final ProductDao dao;

    public ProductService(ProductDao dao) {
        this.dao = dao;
    }

    public Product addProduct(ProductRequest req) {

        if (dao.existsByPartNumber(req.getPartNumber())) {
            throw new DuplicateResourceException("partNumber already exists: " + req.getPartNumber());
        }

        if (req.getPrice() < 0 || req.getStock() < 0) {
            throw new BadRequestException("price or stock cannot be negative");
        }

        // Normalize the partName
        String normalizedName = req.getPartName().trim().toLowerCase();

        Product product = new Product(
                req.getPartNumber(),
                normalizedName,
                req.getCategory(),
                req.getPrice(),
                req.getStock()
        );

        return dao.save(product);
    }

    public List<Product> getAllProducts() {
        return dao.findAll();
    }

    public List<Product> searchByName(String name) {
        if (name == null || name.isBlank()) {
            throw new BadRequestException("search text cannot be empty");
        }
        return dao.searchByName(name);
    }

    public List<Product> filterByCategory(String category) {
        if (category == null || category.isBlank()) {
            throw new BadRequestException("category cannot be empty");
        }
        return dao.filterByCategory(category);
    }

    public List<Product> sortByPriceAsc() {
        return dao.sortByPriceAsc();
    }

    public double inventoryValue() {
        return dao.findAll()
                .stream()
                .mapToDouble(p -> p.getPrice() * p.getStock())
                .sum();
    }
}