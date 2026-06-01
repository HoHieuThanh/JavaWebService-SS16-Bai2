package com.ra.bai2.controller;

import com.ra.bai2.entity.Employee;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class EmployeeController {
    @GetMapping("/api/v1/employees")
    public List<Employee> getEmployees(){
        return List.of(
                new Employee(1L, "Nguyễn Văn A", 10000000.0),
                new Employee(2L, "Trần Thị B", 20000000.0),
                new Employee(3L, "Lê Văn C", 30000000.0)
        );
    }
}
