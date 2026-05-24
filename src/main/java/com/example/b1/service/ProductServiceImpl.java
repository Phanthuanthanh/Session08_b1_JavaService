package com.example.b1.service;

import com.example.b1.dto.InventorySummary;
import com.example.b1.exception.InsufficientStockException;
import com.example.b1.exception.ProductNotFoundException;
import com.example.b1.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;

    @Override
    @Transactional
    public void stockIn(String sku, int quantity, String username, String role) {
        Integer current = productRepository.findQuantityBySku(sku);
        if (current == null) {
            throw new ProductNotFoundException("Product not found for sku: " + sku);
        }
        int updated = productRepository.incrementQuantity(sku, quantity);
        if (updated == 0) {
            throw new ProductNotFoundException("Product not found for sku: " + sku);
        }
    }

    @Override
    @Transactional
    public void stockOut(String sku, int quantity, String username, String role) {
        Integer current = productRepository.findQuantityBySku(sku);
        if (current == null) {
            throw new ProductNotFoundException("Product not found for sku: " + sku);
        }
        if (quantity > current) {
            throw new InsufficientStockException("Insufficient stock for sku: " + sku);
        }
        int updated = productRepository.decrementQuantity(sku, quantity);
        if (updated == 0) {
            throw new ProductNotFoundException("Product not found for sku: " + sku);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public InventorySummary inspectInventory(String username, String role) {
        InventorySummary summary = productRepository.getInventorySummary();
        if (summary == null) {
            return new InventorySummary(0L, 0.0);
        }
        return summary;
    }

    @Override
    @Transactional
    public void deleteProduct(Long id, String username, String role) {
        try {
            productRepository.deleteById(id);
        } catch (EmptyResultDataAccessException ex) {
            throw new ProductNotFoundException("Product not found for id: " + id);
        }
    }
}

