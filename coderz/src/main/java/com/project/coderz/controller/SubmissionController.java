package com.project.coderz.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.coderz.entity.Submission;
import com.project.coderz.service.SubmissionService;

@RestController
@RequestMapping("/submit")
public class SubmissionController {

    @Autowired
    private SubmissionService submissionService;

    @PostMapping
    public Submission submit(@RequestBody Submission submission) {
        return submissionService.submit(submission);
    }
}