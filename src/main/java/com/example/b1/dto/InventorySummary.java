package com.example.b1.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class InventorySummary {
    private Long totalQuantity;
    private Double totalValue;
}

