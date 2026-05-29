package com.ss09.hrm_system.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name= "departments")
@Data
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;
    private String description;
}
