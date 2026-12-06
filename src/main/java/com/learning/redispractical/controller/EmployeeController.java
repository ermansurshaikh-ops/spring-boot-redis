
package com.learning.redispractical.controller;

import com.learning.redispractical.entity.Employee;
import com.learning.redispractical.service.EmployeeService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // Create employee
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Employee createEmployee(@Valid @RequestBody Employee employee) {
        return employeeService.createEmployee(employee);
    }

    // Get employee by ID
    @GetMapping("/{id}")
    public Employee getEmployee(@PathVariable Long id) {
        return employeeService.getEmployee(id) ;
    }

    // Get all employees
    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeService.getAllEmployees();
    }

    // Update employee
    @PutMapping("/{id}")
    public Employee updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody Employee employee) {
        return employeeService.updateEmployee(id, employee);
    }

    // Delete employee
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
    }
    
    @GetMapping("/cache/{id}")
    public Employee getEmployeeWithCache(@PathVariable Long id) {
        return employeeService.getEmployeeWithCache(id);
    }
    
    @PutMapping("/cache/{id}")
    public Employee updateEmployeeWithCache(
            @PathVariable Long id,
            @RequestBody Employee employee) {

        return employeeService.updateEmployeeWithCache(id, employee);
    }
    
    @DeleteMapping("/cache/{id}")
    public ResponseEntity<Void> deleteEmployeeWithCache(@PathVariable Long id) {

        employeeService.deleteEmployeeWithCache(id);

        return ResponseEntity.noContent().build();
    }
    
}
