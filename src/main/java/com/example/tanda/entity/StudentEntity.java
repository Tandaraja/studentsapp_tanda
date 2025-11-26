package com.example.tanda.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "student")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false, length = 10)
    private String nim;

    @Column(nullable = false, length = 50)
    private String fullname;

    @Column(columnDefinition = "TEXT")
    private String address;

    private String dob; // YYYY-MM-DD
}
