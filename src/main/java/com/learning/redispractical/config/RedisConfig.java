
package com.learning.redispractical.config;

import com.learning.redispractical.dto.Employee;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.JacksonJsonRedisSerializer;
import org.springframework.data.redis.serializer.StringRedisSerializer;
import java.util.List;

@Configuration
public class RedisConfig {

    @Bean
    public RedisTemplate<String, Employee> employeeRedisTemplate(
            RedisConnectionFactory connectionFactory) {

        RedisTemplate<String, Employee> template = new RedisTemplate<>();

        // Connect RedisTemplate to the Redis server
        template.setConnectionFactory(connectionFactory);

        // Store Redis keys as readable strings
        template.setKeySerializer(new StringRedisSerializer());

        // Convert Employee objects into JSON and JSON back into Employee
        template.setValueSerializer(
                new JacksonJsonRedisSerializer<>(Employee.class));

        // Configure readable keys for Redis Hash operations
        template.setHashKeySerializer(new StringRedisSerializer());

        // Configure JSON serialization for Employee hash values
        template.setHashValueSerializer(
                new JacksonJsonRedisSerializer<>(Employee.class));

        template.afterPropertiesSet();

        return template;
    }
    
    @Bean
    public RedisTemplate<String, com.learning.redispractical.entity.Employee>
            employeeEntityRedisTemplate(
                    RedisConnectionFactory connectionFactory) {

        RedisTemplate<String, com.learning.redispractical.entity.Employee> template =
                new RedisTemplate<>();

        template.setConnectionFactory(connectionFactory);

        // Store Redis keys as readable strings.
        template.setKeySerializer(new StringRedisSerializer());

        // Store Employee objects as JSON.
        template.setValueSerializer(
                new JacksonJsonRedisSerializer<>(
                        com.learning.redispractical.entity.Employee.class));

        template.afterPropertiesSet();

        return template;
    }
    
}
