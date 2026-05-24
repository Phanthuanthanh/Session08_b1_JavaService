package com.example.b1.aspect;

import com.example.b1.entity.InventoryLog;
import com.example.b1.repository.InventoryLogRepository;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@RequiredArgsConstructor
public class ActivityLogAspect {
    private final InventoryLogRepository inventoryLogRepository;

    @AfterReturning("execution(* com.example.b1.service.ProductService.stock*(..)) && args(sku, quantity, username, role)")
    public void logStockChange(JoinPoint joinPoint, String sku, int quantity, String username, String role) {
        String action = joinPoint.getSignature().getName();
        LocalDateTime timestamp = LocalDateTime.now();
        String detail = "[" + timestamp + "] - User: " + username + " performed " + action
                + " successfully. Quantity changed: " + quantity;
        InventoryLog log = new InventoryLog(null, timestamp, username, action, detail);
        inventoryLogRepository.save(log);
    }
}

