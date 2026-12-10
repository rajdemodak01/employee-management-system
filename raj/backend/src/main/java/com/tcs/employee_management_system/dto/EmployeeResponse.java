package com.tcs.employee_management_system.dto;

public record EmployeeResponse(
        Long id,
        String firstName,
        String lastName,
        String email,
        String department,
        String jobTitle
) {
}
