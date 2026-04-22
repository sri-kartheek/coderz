package com.project.coderz.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.project.coderz.entity.Submission;

public interface SubmissionRepository extends JpaRepository<Submission, Long> {
}