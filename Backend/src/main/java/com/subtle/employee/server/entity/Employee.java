package com.subtle.employee.server.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import jakarta.validation.constraints.Pattern;

@Entity
@Data
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // NAME VALIDATION
    @NotBlank(message = "Name cannot be empty")
    @Size(min = 3, max = 50, message = "Name must be between 3 and 50 characters")
    private String name;

    // EMAIL VALIDATION
    @NotBlank(message = "Email cannot be empty")
    @Email(message = "Invalid email format")
    private String email;

    // PHONE VALIDATION (10 digits)
    @NotBlank(message = "Phone cannot be empty")
    @Pattern(
            regexp = "^[6-9][0-9]{9}$",
            message = "Phone number must start with 6-9 and be 10 digits"
    )
    private String phone;

    // DEPARTMENT VALIDATION
    @NotBlank(message = "Department cannot be empty")
    @Size(max = 30, message = "Department cannot exceed 30 characters")
    private String department;
}
