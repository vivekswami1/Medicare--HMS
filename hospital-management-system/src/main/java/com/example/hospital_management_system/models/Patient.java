package com.example.hospital_management_system.models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
        name = "patient",
        uniqueConstraints = @UniqueConstraint(columnNames = {"name", "age", "gender"})
)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private int age;
    private String name;
    private String gender;
}
