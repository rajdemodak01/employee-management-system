
package com.employee.management.service;

import com.employee.management.entity.Employee;
import com.employee.management.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import com.employee.management.exception.EmployeeNotFoundException;


import java.util.List;

@Service
public class EmployeeService {

        //variable from repo
    private final EmployeeRepository employeeRepository;

    //Constructor injection
    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository=employeeRepository;
    }

    //CREATE employee
    public Employee saveEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    //GET all employees
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }
    // GET employee by ID
    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() ->
                        new EmployeeNotFoundException(
                                "Employee not found with id: " + id
                        ));
    }
    //UPDATE employee
    public Employee updateEmployee(Long id, Employee updatedEmployee) {

        Employee employee = getEmployeeById(id);


        employee.setFirstName(updatedEmployee.getFirstName());
        employee.setLastName(updatedEmployee.getLastName());
        employee.setEmail(updatedEmployee.getEmail());
        employee.setDepartment(updatedEmployee.getDepartment());
        employee.setJobTitle(updatedEmployee.getJobTitle());

        return employeeRepository.save(employee);
    }


    //DELETE employee
    public void deleteEmployee(Long id) {
        Employee employee = getEmployeeById(id);
        employeeRepository.delete(employee);
    }
}
