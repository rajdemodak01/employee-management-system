package com.tcs.employee_management_system.service.impl;

import com.tcs.employee_management_system.dto.EmployeeRequest;
import com.tcs.employee_management_system.dto.EmployeeResponse;
import com.tcs.employee_management_system.entity.Employee;
import com.tcs.employee_management_system.exception.DuplicateEmailException;
import com.tcs.employee_management_system.exception.EmployeeNotFoundException;
import com.tcs.employee_management_system.repository.EmployeeRepository;
import com.tcs.employee_management_system.service.EmployeeService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {
    private final EmployeeRepository employeeRepository;
    public EmployeeServiceImpl(EmployeeRepository employeeRepository){
        this.employeeRepository=employeeRepository;
    }

    @Override
    public EmployeeResponse createEmployee(EmployeeRequest request) {
        String email= request.getEmail().trim().toLowerCase();
        if(employeeRepository.existsByEmail(email)){
            throw new DuplicateEmailException("An employee with this email already exists");
        }

        Employee employee=new Employee();
        employee.setFirstName(request.getFirstName().trim());
        employee.setLastName(request.getLastName().trim());
        employee.setEmail(email);
        employee.setDepartment(request.getDepartment().trim());
        employee.setJobTitle(request.getJobTitle().trim());

        Employee savedEmployee=employeeRepository.save(employee);

        return new EmployeeResponse(
                savedEmployee.getId(),
                savedEmployee.getFirstName(),
                savedEmployee.getLastName(),
                savedEmployee.getEmail(),
                savedEmployee.getDepartment(),
                savedEmployee.getJobTitle()
        );
    }

    @Override
    public List<EmployeeResponse> getAllEmployees() {
        List<Employee> employees=employeeRepository.findAll();
        return employees.stream().map(employee -> new EmployeeResponse(
                employee.getId(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getEmail(),
                employee.getDepartment(),
                employee.getJobTitle()
        )).toList();
    }

    @Override
    public EmployeeResponse getEmployeeById(Long id) {
        Employee employee=employeeRepository.findById(id)
                .orElseThrow(()->new EmployeeNotFoundException("Employee not found with the id: "+id));
        return new EmployeeResponse(
                employee.getId(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getEmail(),
                employee.getDepartment(),
                employee.getJobTitle()
        );
    }

    @Override
    public EmployeeResponse updateEmployee(Long id, EmployeeRequest request) {
        Employee employee=employeeRepository.findById(id)
                .orElseThrow(()->new EmployeeNotFoundException("Employee not found with the id: "+id));
        String email= request.getEmail().trim().toLowerCase();
        if(employeeRepository.existsByEmailAndIdNot(email,id)){
            throw new DuplicateEmailException("An employee with this email already exists");
        }
        employee.setFirstName(request.getFirstName().trim());
        employee.setLastName(request.getLastName().trim());
        employee.setEmail(email);
        employee.setDepartment(request.getDepartment().trim());
        employee.setJobTitle(request.getJobTitle().trim());

        Employee updatedEmployee=employeeRepository.save(employee);

        return new EmployeeResponse(
                updatedEmployee.getId(),
                updatedEmployee.getFirstName(),
                updatedEmployee.getLastName(),
                updatedEmployee.getEmail(),
                updatedEmployee.getDepartment(),
                updatedEmployee.getJobTitle()
        );
    }

    @Override
    public void deleteEmployee(Long id) {
        Employee employee=employeeRepository.findById(id)
                .orElseThrow(()->new EmployeeNotFoundException("Employee not found with the id: "+id));
        employeeRepository.delete(employee);
    }
}
