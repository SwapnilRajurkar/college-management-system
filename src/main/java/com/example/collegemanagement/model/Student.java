package com.example.collegemanagement.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

@Entity
@Data
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Course is required")
    private String course;

    @NotNull(message = "Fees is required")
    @Positive(message = "Fees must be greater than 0")
    private Double fees;

    @NotBlank(message = "Email is required")
    @Email(message = "Enter valid email format")
    private String email;
}