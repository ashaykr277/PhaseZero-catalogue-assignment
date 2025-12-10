package com.springboot.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class ProductRequest {

    @NotBlank(message = "partNumber is required")
    private String partNumber;

    @NotBlank(message = "partName is required")
    private String partName;

    @NotBlank(message = "category is required")
    private String category;

    @Min(value = 0, message = "price cannot be negative")
    private double price;

    @Min(value = 0, message = "stock cannot be negative")
    private int stock;

    public ProductRequest() {}

    public ProductRequest(String partNumber, String partName, String category, double price, int stock) {
        this.partNumber = partNumber;
        this.partName = partName;
        this.category = category;
        this.price = price;
        this.stock = stock;
    }

    // getters and setters
    public String getPartNumber() { return partNumber; }
    public void setPartNumber(String partNumber) { this.partNumber = partNumber; }

    public String getPartName() { return partName; }
    public void setPartName(String partName) { this.partName = partName; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
}