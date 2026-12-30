package com.server.springbatch.controllers;

import org.springframework.batch.core.BatchStatus;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.JobExecution;
import org.springframework.batch.core.job.parameters.JobParametersBuilder;
import org.springframework.batch.core.launch.JobOperator;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
import java.util.Map;

@RestController
public class TestController {

    private final JobOperator jobOperator;
    private final Job sequentialJob;
    private final Job parallelJob;
    private final Job complexJob;

    public TestController(JobOperator jobOperator, Job sequentialJob, Job parallelJob, Job complexJob) {
        this.jobOperator = jobOperator;
        this.sequentialJob = sequentialJob;
        this.parallelJob = parallelJob;
        this.complexJob = complexJob;
    }

    @GetMapping("/startSequentialJob")
    public Map<String, Object> startSequentialJob() throws Exception {
        var params = new JobParametersBuilder().addDate("date", new Date()).toJobParameters();
        JobExecution jobExecution = jobOperator.start(sequentialJob, params);
        if (!jobExecution.getStatus().equals(BatchStatus.COMPLETED)) {
            throw new RuntimeException("Job failure " + jobExecution.getExitStatus());
        }
        return Map.of("job", sequentialJob.getName(), "id", jobExecution.getId(), "status", jobExecution.getStatus());
    }

    @GetMapping("/startParallelJob")
    public Map<String, Object> startParallelJob() throws Exception {
        var params = new JobParametersBuilder().addDate("date", new Date()).toJobParameters();
        JobExecution jobExecution = jobOperator.start(parallelJob, params);
        if (!jobExecution.getStatus().equals(BatchStatus.COMPLETED)) {
            throw new RuntimeException("Job failure " + jobExecution.getExitStatus());
        }
        return Map.of("job", parallelJob.getName(), "id", jobExecution.getId(), "status", jobExecution.getStatus());
    }

    @GetMapping("/startComplexJob")
    public Map<String, Object> startComplexJob() throws Exception {
        var params = new JobParametersBuilder().addDate("date", new Date()).toJobParameters();
        JobExecution jobExecution = jobOperator.start(complexJob, params);
        if (!jobExecution.getStatus().equals(BatchStatus.COMPLETED)) {
            throw new RuntimeException("Job failure " + jobExecution.getExitStatus());
        }
        return Map.of("job", complexJob.getName(), "id", jobExecution.getId(), "status", jobExecution.getStatus());
    }
}
