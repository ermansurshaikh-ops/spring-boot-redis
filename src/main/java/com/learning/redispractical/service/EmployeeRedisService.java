package com.learning.redispractical.service;

import com.learning.redispractical.config.RedisConfig;
import com.learning.redispractical.dto.Employee;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class EmployeeRedisService {

	@Autowired
    private final RedisTemplate<String, Employee> redisTemplate;

    public EmployeeRedisService(
            RedisTemplate<String, Employee> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public void saveEmployee(Employee employee) {
        redisTemplate.opsForValue()
                .set("employee:" + employee.getId(), employee);
    }

    public Employee getEmployee(Long id) {
        return redisTemplate.opsForValue()
                .get("employee:" + id);
    }
}