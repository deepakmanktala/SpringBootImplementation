package com.deepakmanktalajob.jobsearchapp.job.impl;

import com.deepakmanktalajob.jobsearchapp.job.Job;
import com.deepakmanktalajob.jobsearchapp.job.JobService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Service
public class JobServiceImpl implements JobService {

    private List<Job> jobs = new ArrayList<>();
    private Long nextId = 1L;
    private Long delete_id = 1L;

    @Override
    public List<Job> findAll() {
        return jobs;
    }

    @Override
    public void createJob(Job job) {
        job.setId(nextId++);
        jobs.add(job);

    }

    @Override
    public Job getJobByID(Long id) {
        for (Job job: jobs) {
            if (job.getId().equals(id))
            {
                return job;
            }
        }
        return null;
    }

    public boolean deleteJobById(Long id) {
        Iterator<Job> iterator = jobs.iterator();
        while (iterator.hasNext()) {
            Job job = iterator.next();
            if (job.getId().equals(id)) {
                iterator.remove();
                return true;
            }
        }
        return false;

    }

    @Override
    public boolean updateJob(Long id, Job updatedJob) {
        for (Job job: jobs)
        {
            if (job.getId().equals(id))
            {
                job.setTitle(updatedJob.getTitle());
                job.setDescription(updatedJob.getDescription());
                job.setMinSalary(updatedJob.getMinSalary());
                job.setMaxSalary(updatedJob.getMaxSalary());
                job.setLocation(updatedJob.getLocation());
                return true;
//                job.setId(updatedJob.getId()); ID is unique identifier which should not be updated at all - It is a bad practice
            }
        }
        return false;
    }
}
