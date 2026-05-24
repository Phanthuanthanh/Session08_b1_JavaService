package com.example.b1.repository;

import com.example.b1.dto.InventorySummary;
import com.example.b1.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface ProductRepository extends JpaRepository<Product, Long> {
    @Query("select p.quantity from Product p where p.sku = :sku")
    Integer findQuantityBySku(@Param("sku") String sku);

    @Modifying
    @Transactional
    @Query("update Product p set p.quantity = p.quantity + :quantity where p.sku = :sku")
    int incrementQuantity(@Param("sku") String sku, @Param("quantity") int quantity);

    @Modifying
    @Transactional
    @Query("update Product p set p.quantity = p.quantity - :quantity where p.sku = :sku")
    int decrementQuantity(@Param("sku") String sku, @Param("quantity") int quantity);

    @Query("select new com.example.b1.dto.InventorySummary(coalesce(sum(p.quantity), 0), coalesce(sum(p.quantity * p.price), 0)) from Product p")
    InventorySummary getInventorySummary();
}

