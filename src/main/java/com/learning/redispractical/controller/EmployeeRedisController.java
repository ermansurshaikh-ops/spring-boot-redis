
package com.learning.redispractical.controller;

import com.learning.redispractical.dto.Employee;
import com.learning.redispractical.service.EmployeeRedisService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/redis/employees")
public class EmployeeRedisController {

	@Autowired
    private final EmployeeRedisService employeeRedisService;

    public EmployeeRedisController(EmployeeRedisService employeeRedisService) {
        this.employeeRedisService = employeeRedisService;
    }

    // Save complete Employee object in Redis
    @PostMapping
    public String saveEmployee(@RequestBody Employee employee) {
        employeeRedisService.saveEmployee(employee);
        return "Employee saved in Redis";
    }

    // Retrieve Employee object from Redis using ID
    @GetMapping("/{id}")
    public Employee getEmployee(@PathVariable Long id) {
        return employeeRedisService.getEmployee(id);
    }
}
