package com.devops.studentmanagement.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name="students")
public class Student {

    @Setter
    @Getter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Getter
    @Setter
    @NotBlank(message = "Name is required")
    @Column(nullable = false)
    private String name;

    @Getter
    @Setter
    @NotBlank(message = "Email ID is required")
    @Email(message = "Invalid Email Format")
    @Column(nullable = false, unique = true)
    private String email;

    @Getter
    @Setter
    @NotNull(message = "Age is Required")
    @Min(value = 1,message = "Age must be greater than 1")
    private Integer age;

    @Getter
    @Setter
    private String course;

    @Setter
    private LocalDateTime createdAt;

    @PrePersist
    public void onCreate(){
        this.createdAt = LocalDateTime.now();

    }

    public Student() { }
    public Student(String name, String email, Integer age, String course) {
        this.name = name;
        this.email = email;
        this.age = age;
        this.course = course;
    }

    public LocalDateTime getCreatedAt() {
            return createdAt;
    }
}
