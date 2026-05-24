package com.example.b1.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {
    @Before("execution(* com.example.b1.service.ProductService.deleteProduct(..)) && args(id, username, role)")
    public void checkAdmin(Long id, String username, String role) {
        if (!"ADMIN".equalsIgnoreCase(role)) {
            throw new SecurityException("Only ADMIN can delete products");
        }
    }
}

