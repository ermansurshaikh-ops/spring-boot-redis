
package com.learning.redispractical.repository;

import com.learning.redispractical.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // Find employee using email
    Employee findByEmail(String email);

}
