package com.springboot.controller;

import com.springboot.dto.ProductRequest;
import com.springboot.dto.ResponseStructure;
import com.springboot.entity.Product;
import com.springboot.service.ProductService;


import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    // 1. Add Product
    @PostMapping
    public ResponseEntity<ResponseStructure<Product>> addProduct(@Valid @RequestBody ProductRequest request) {

        Product created = service.addProduct(request);

        ResponseStructure<Product> response = new ResponseStructure<>(
                201,
                "Product created successfully",
                created
        );

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // 2. List All
    @GetMapping
    public ResponseEntity<ResponseStructure<List<Product>>> getAllProducts() {

        List<Product> products = service.getAllProducts();

        ResponseStructure<List<Product>> response = new ResponseStructure<>(
                200,
                "All products fetched",
                products
        );

        return ResponseEntity.ok(response);
    }

    // 3. Search by name
    @GetMapping("/search")
    public ResponseEntity<ResponseStructure<List<Product>>> search(
            @RequestParam String name
    ) {
        List<Product> results = service.searchByName(name);

        ResponseStructure<List<Product>> response = new ResponseStructure<>(
                200,
                "Search results",
                results
        );

        return ResponseEntity.ok(response);
    }

    // 4. Filter by category
    @GetMapping("/filter")
    public ResponseEntity<ResponseStructure<List<Product>>> filter(
            @RequestParam String category
    ) {
        List<Product> results = service.filterByCategory(category);

        ResponseStructure<List<Product>> response = new ResponseStructure<>(
                200,
                "Filtered results",
                results
        );

        return ResponseEntity.ok(response);
    }

    // 5. Sort by price ASC
    @GetMapping("/sort/price")
    public ResponseEntity<ResponseStructure<List<Product>>> sortByPrice() {

        List<Product> results = service.sortByPriceAsc();

        ResponseStructure<List<Product>> response = new ResponseStructure<>(
                200,
                "Sorted by price (ASC)",
                results
        );

        return ResponseEntity.ok(response);
    }

    // 6. Total Inventory Value
    @GetMapping("/inventory/value")
    public ResponseEntity<ResponseStructure<Double>> inventoryValue() {

        double value = service.inventoryValue();

        ResponseStructure<Double> response = new ResponseStructure<>(
                200,
                "Total inventory value calculated",
                value
        );

        return ResponseEntity.ok(response);
    }
}