package com.deepakmanktalajob.jobsearchapp.job;

import java.util.List;

public interface JobService {
// It is defined as an interface for loose coupling
    // Always separate the interface and the implementations as a best practice
    // List the methods in an interface which should be implemented in the JobServicimpl class

    List<Job> findAll(); // It will return all the jobs
    void createJob(Job job); // this method will create the job

    Job getJobByID(Long id);

    boolean deleteJobById(Long id);

    boolean updateJob(Long id, Job updatedJob);
}
