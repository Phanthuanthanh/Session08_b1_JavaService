package com.example.b1.service;

import com.example.b1.dto.InventorySummary;

public interface ProductService {
    void stockIn(String sku, int quantity, String username, String role);

    void stockOut(String sku, int quantity, String username, String role);

    InventorySummary inspectInventory(String username, String role);

    void deleteProduct(Long id, String username, String role);
}

