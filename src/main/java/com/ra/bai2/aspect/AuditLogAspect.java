package com.ra.bai2.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
public class AuditLogAspect {
    @After("execution(* com.ra.bai2.controller.EmployeeController.getEmployees(..))")
    public void logEmployees(JoinPoint joinPoint) {
        String userName = SecurityContextHolder.getContext().getAuthentication().getName();
        String methodName = joinPoint.getSignature().getName();
        System.out.println( "[AUDIT LOG] Tài khoản '" +
                userName +
                "' đã gọi hàm '" +
                methodName +
                "' vào lúc " +
                LocalDateTime.now());
    }
}
