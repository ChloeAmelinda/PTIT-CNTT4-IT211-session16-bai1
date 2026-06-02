package project.bai1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import project.bai1.Entity.Employee;

import java.util.List;

@RestController

public class EmployeeController {
    @GetMapping("/api/v1/employees")
    public List<Employee> getAllEmployees() {
        return List.of(
                new Employee(1L, "John Doe", 12.3),
                new Employee(2L, "Jane Smith", 343.5),
                new Employee(3L, "Alice Johnson", 45645.6)
        );
    }
}
