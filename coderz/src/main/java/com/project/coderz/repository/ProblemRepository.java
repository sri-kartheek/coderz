package com.project.coderz.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.project.coderz.entity.Problem;

public interface ProblemRepository extends JpaRepository<Problem, Long> {
}