package com.example.demo.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Result
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;
    @Column(nullable = false)
    int userId;
    @Column(nullable = false)
    String subject;
    @Column(nullable = false)
    int semester;
    @Column(nullable = false)
    double marks;
    @Column(nullable = false)
    double maxMarks;
}
