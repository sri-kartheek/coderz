package com.project.coderz.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Submission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String code;

    private String userOutput;

    private String result; // PASS or FAIL

    @ManyToOne
    @JoinColumn(name = "problem_id")
    private Problem problem;
}