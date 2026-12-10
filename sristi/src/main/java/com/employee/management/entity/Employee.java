
package com.employee.management.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "employees")

public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "First name is required")
    private String firstName;

    @NotBlank(message = "Last name is required")
    private String lastName;

    @Email(message = "Enter a valid email")
    @NotBlank(message = "Email is required")
    @Column(unique = true)
    private String email;

    @NotBlank(message = "Department is required")
    private String department;

    @NotBlank(message = "Job title is required")
    private String jobTitle;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public @NotBlank(message = "First name is required") String getFirstName() {
        return firstName;
    }

    public void setFirstName(@NotBlank(message = "First name is required") String firstName) {
        this.firstName = firstName;
    }

    public @NotBlank(message = "Last name is required") String getLastName() {
        return lastName;
    }

    public void setLastName(@NotBlank(message = "Last name is required") String lastName) {
        this.lastName = lastName;
    }

    public @Email(message = "Enter a valid email") @NotBlank(message = "Email is required") String getEmail() {
        return email;
    }

    public void setEmail(@Email(message = "Enter a valid email") @NotBlank(message = "Email is required") String email) {
        this.email = email;
    }

    public @NotBlank(message = "Department is required") String getDepartment() {
        return department;
    }

    public void setDepartment(@NotBlank(message = "Department is required") String department) {
        this.department = department;
    }

    public @NotBlank(message = "Job title is required") String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(@NotBlank(message = "Job title is required") String jobTitle) {
        this.jobTitle = jobTitle;
    }
}

// Getters and Setters
//
//public Long getId() {
//    return id;
//}
//
//public void setId(Long id) {
//    this.id = id;
//}
//
//public String getFirstName() {
//    return firstName;
//}
//
//public void setFirstName(String firstName) {
//    this.firstName = firstName;
//}
//
//public String getLastName() {
//    return lastName;
//}
//
//public void setLastName(String lastName) {
//    this.lastName = lastName;
//}
//
//public String getEmail() {
//    return email;
//}
//
//public void setEmail(String email) {
//    this.email = email;
//}
//
//public String getDepartment() {
//    return department;
//}
//
//public void setDepartment(String department) {
//    this.department = department;
//}
//
//public String getJobTitle() {
//    return jobTitle;
//}
//
//public void setJobTitle(String jobTitle) {
//    this.jobTitle = jobTitle;
//}
