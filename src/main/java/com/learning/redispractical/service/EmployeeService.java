
package com.learning.redispractical.service;

import com.learning.redispractical.entity.Employee;
import com.learning.redispractical.exception.EmployeeNotFoundException;
import com.learning.redispractical.repository.EmployeeRepository;
import com.learning.redispractical.utils.RedisCacheKeys;

import tools.jackson.databind.ObjectMapper;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import tools.jackson.core.type.TypeReference;

import java.time.Duration;
import java.util.List;

@Service
public class EmployeeService {
	
	private final EmployeeRepository employeeRepository;
	private final StringRedisTemplate stringRedisTemplate;

	@Qualifier("employeeEntityRedisTemplate")
	private final RedisTemplate<String, Employee> redisTemplate;
	
	private final ObjectMapper objectMapper;
	

	public EmployeeService(EmployeeRepository employeeRepository,
						   @Qualifier("employeeEntityRedisTemplate") RedisTemplate<String, Employee> redisTemplate, ObjectMapper objectMapper, StringRedisTemplate stringRedisTemplate) {
		this.employeeRepository = employeeRepository;
		this.redisTemplate = redisTemplate;
		this.objectMapper = objectMapper;
		this.stringRedisTemplate = stringRedisTemplate;
	}

	
    // Create employee
    public Employee createEmployee(Employee employee) {
    	Employee savedEmployee = employeeRepository.save(employee);

        // Invalidate employee list cache
        stringRedisTemplate.delete(RedisCacheKeys.EMPLOYEE_LIST);

        return savedEmployee;
        
    }

    // Get employee by ID
    @Cacheable(value = "employees", key = "#id")
    public Employee getEmployee(Long id) {
    	System.out.println("Employee Cache MISS for ID: " + id);

        return employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(id));
    	
//    	 // 1. without @Cacheable Check Redis first
//        String cacheKey = RedisCacheKeys.EMPLOYEE_RECORD + id;
//
//       
//        Employee cachedEmployee = redisTemplate.opsForValue().get(cacheKey);
//
//        if (cachedEmployee != null) {
//            System.out.println("Redis Cache HIT for employee ID: " + id);
//            return cachedEmployee;
//        }
//
//        // 2. Cache MISS - fetch from PostgreSQL
//        System.out.println("Redis Cache MISS for employee ID: " + id);
//
//        Employee employee = employeeRepository.findById(id)
//                .orElseThrow(() -> new EmployeeNotFoundException(id));
//
//        // 3. Store employee in Redis
//        redisTemplate.opsForValue().set(
//        	    cacheKey,
//        	    employee,
//        	    Duration.ofMinutes(10)
//        	);
//        return employee;
    }
    // Get all employees
    public List<Employee> getAllEmployees() {

        String cacheKey = RedisCacheKeys.EMPLOYEE_LIST;

        // 1. Check Redis
        String cachedEmployees = stringRedisTemplate
                .opsForValue().get(cacheKey);

        if (cachedEmployees != null) {
            System.out.println("Employee List Cache HIT");

            return objectMapper.readValue(
                    cachedEmployees,
                    new TypeReference<List<Employee>>() {}
            );
        }

        // 2. Cache MISS - fetch from PostgreSQL
        System.out.println("Employee List Cache MISS");

        List<Employee> employees = employeeRepository.findAll();

        // 3. Convert list to JSON and store in Redis
        String json = objectMapper.writeValueAsString(employees);

        stringRedisTemplate.opsForValue().set(
        	    cacheKey,
        	    json,
        	    Duration.ofMinutes(10)
        	);

        return employees;
    }
    
    
    // Update employee
    @Caching(
    	    put = {
    	        @CachePut(value = "employees", key = "#id")
    	    },
    	    evict = {
    	        @CacheEvict(value = "employeeDetails", key = "#id"),
    	        @CacheEvict(value = "employeeList", allEntries = true)
    	    }
    	)

    public Employee updateEmployee(Long id, Employee updatedEmployee) {
    	
    	
    	Employee existingEmployee = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(id));

        existingEmployee.setName(updatedEmployee.getName());
        existingEmployee.setEmail(updatedEmployee.getEmail());
        existingEmployee.setDepartment(updatedEmployee.getDepartment());
        existingEmployee.setDesignation(updatedEmployee.getDesignation());
        existingEmployee.setSalary(updatedEmployee.getSalary());
        existingEmployee.setJoiningDate(updatedEmployee.getJoiningDate());
        existingEmployee.setStatus(updatedEmployee.getStatus());

        return employeeRepository.save(existingEmployee);
        
//    	//update employee without @CachePut
//    	
//        Employee existingEmployee = getEmployee(id);
//
//        existingEmployee.setName(updatedEmployee.getName());
//        existingEmployee.setEmail(updatedEmployee.getEmail());
//        existingEmployee.setDepartment(updatedEmployee.getDepartment());
//        existingEmployee.setDesignation(updatedEmployee.getDesignation());
//        existingEmployee.setSalary(updatedEmployee.getSalary());
//        existingEmployee.setJoiningDate(updatedEmployee.getJoiningDate());
//        existingEmployee.setStatus(updatedEmployee.getStatus());
//
//        Employee savedEmployee = employeeRepository.save(existingEmployee);
//
//        // Invalidate Redis cache after updating PostgreSQL
//        redisTemplate.delete(RedisCacheKeys.EMPLOYEE_RECORD + id);
//        stringRedisTemplate.delete(RedisCacheKeys.EMPLOYEE_LIST);
//
//        return savedEmployee;
    }

    @Cacheable(value = "employeeDetails", key = "#id")
    public Employee getEmployeeWithCache(Long id) {

        System.out.println("Fetching employee from PostgreSQL");

        return employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(id));
    }
    
    @CachePut(value = "employeeDetails", key = "#id")
    public Employee updateEmployeeWithCache(Long id, Employee updatedEmployee) {

        Employee existingEmployee = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(id));

        existingEmployee.setName(updatedEmployee.getName());
        existingEmployee.setEmail(updatedEmployee.getEmail());
        existingEmployee.setDepartment(updatedEmployee.getDepartment());
        existingEmployee.setDesignation(updatedEmployee.getDesignation());
        existingEmployee.setSalary(updatedEmployee.getSalary());
        existingEmployee.setJoiningDate(updatedEmployee.getJoiningDate());
        existingEmployee.setStatus(updatedEmployee.getStatus());

        return employeeRepository.save(existingEmployee);
    }
    
    @CacheEvict(value = "employeeDetails", key = "#id")
    public void deleteEmployeeWithCache(Long id) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(id));

        employeeRepository.delete(employee);
    }
    // Delete employee
    public void deleteEmployee(Long id) {

        Employee employee = getEmployee(id);

        employeeRepository.delete(employee);

        // Remove employee from Redis cache
        redisTemplate.delete(RedisCacheKeys.EMPLOYEE_RECORD + id);
        stringRedisTemplate.delete(RedisCacheKeys.EMPLOYEE_LIST);
    }
}
