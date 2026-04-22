package com.project.coderz.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.coderz.entity.Submission;
import com.project.coderz.entity.Problem;
import com.project.coderz.repository.SubmissionRepository;
import com.project.coderz.repository.ProblemRepository;

@Service
public class SubmissionService {

    @Autowired
    private SubmissionRepository submissionRepository;

    @Autowired
    private ProblemRepository problemRepository;

    public Submission submit(Submission submission) {

        // 🔥 Fetch full problem from DB
        Problem problem = problemRepository
                .findById(submission.getProblem().getId())
                .orElseThrow(() -> new RuntimeException("Problem not found"));

        submission.setProblem(problem);

        // 🔥 Evaluation logic
        if (submission.getUserOutput().equals(problem.getExpectedOutput())) {
            submission.setResult("PASS");
        } else {
            submission.setResult("FAIL");
        }

        return submissionRepository.save(submission);
    }
}