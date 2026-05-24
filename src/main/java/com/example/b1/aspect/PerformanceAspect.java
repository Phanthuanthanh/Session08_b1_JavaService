package com.example.b1.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class PerformanceAspect {
    @Around("execution(* com.example.b1.service.ProductService.inspectInventory(..)) && args(username, role)")
    public Object track(ProceedingJoinPoint joinPoint, String username, String role) throws Throwable {
        long start = System.currentTimeMillis();
        try {
            return joinPoint.proceed();
        } finally {
            long duration = System.currentTimeMillis() - start;
            System.out.println("inspectInventory took " + duration + " ms");
        }
    }
}

