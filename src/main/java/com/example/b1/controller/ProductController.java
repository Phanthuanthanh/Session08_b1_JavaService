package com.example.b1.controller;

import com.example.b1.dto.ActionResponse;
import com.example.b1.dto.InventorySummary;
import com.example.b1.dto.StockRequest;
import com.example.b1.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @PostMapping("/stock-in")
    public ResponseEntity<ActionResponse> stockIn(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @Valid @RequestBody StockRequest request
    ) {
        productService.stockIn(request.getSku(), request.getQuantity(), username, role);
        return ResponseEntity.ok(new ActionResponse("Stock in successful"));
    }

    @PostMapping("/stock-out")
    public ResponseEntity<ActionResponse> stockOut(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @Valid @RequestBody StockRequest request
    ) {
        productService.stockOut(request.getSku(), request.getQuantity(), username, role);
        return ResponseEntity.ok(new ActionResponse("Stock out successful"));
    }

    @GetMapping("/inspect")
    public ResponseEntity<InventorySummary> inspect(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role
    ) {
        return ResponseEntity.ok(productService.inspectInventory(username, role));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ActionResponse> deleteProduct(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @PathVariable Long id
    ) {
        productService.deleteProduct(id, username, role);
        return ResponseEntity.ok(new ActionResponse("Delete successful"));
    }
}

