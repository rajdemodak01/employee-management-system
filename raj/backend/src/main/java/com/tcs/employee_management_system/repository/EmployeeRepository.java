package com.tcs.employee_management_system.repository;

import com.tcs.employee_management_system.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    boolean existsByEmail(String email); //this automatically checks whether email is already exists in db or not
    boolean existsByEmailAndIdNot(String email, Long id); //this automatically checks if email exists other than the passed id employee
}
