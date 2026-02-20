package com.zestIndia.dto;

import jakarta.validation.constraints.NotBlank;

public class ProductRequest {

    @NotBlank
    private String productName;

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }
}