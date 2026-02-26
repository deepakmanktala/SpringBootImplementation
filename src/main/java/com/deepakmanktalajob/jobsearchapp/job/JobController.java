package com.deepakmanktalajob.jobsearchapp.job;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
//
//import static com.sun.beans.introspect.PropertyInfo.Name.description;
//import static jdk.javadoc.internal.doclets.formats.html.markup.HtmlStyles.title;

@RestController
public class JobController {

    private JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

//    @GetMapping("/jobs")
//    public List<Job> findAll(){
//        return jobService.findAll();
    @GetMapping("/jobs")
    public ResponseEntity<List<Job>> findall(){
        return ResponseEntity.ok(jobService.findAll());
    }



    @PostMapping("/jobs")
    public ResponseEntity<String> createJob(@RequestBody Job job){
        jobService.createJob(job);
        return new ResponseEntity<>("Job added successfully.", HttpStatus.CREATED);
    }

//    @GetMapping("/jobs/{oldid}")
//    public Job getJobByID(@PathVariable Long oldid){
//
////        HttpStatus
////        ResponseEntity
//
////        HttpStatus
//
//        Job job = jobService.getJobByID(oldid);
//        if (job != null)
//            return job;
//        return new Job(1L, "TEST JOB", "TEST description", "6000000", "10000000","BLR");

    @GetMapping("/jobs/{id}")

    public ResponseEntity<Job> getJobByID(@PathVariable Long id){
        Job job = jobService.getJobByID(id);

        if (job != null)
            return new ResponseEntity<> (job,HttpStatus.OK);
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }

    @DeleteMapping("/jobs/{id}")

    public ResponseEntity<String> deleteJob(@PathVariable Long id){
        boolean deleted = jobService.deleteJobById(id);
        if (deleted)
            return new ResponseEntity<>("Job Deleted Successfully",HttpStatus.OK);
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }

    @PutMapping("/jobs/{id}")

    public ResponseEntity<String> updateJob(@PathVariable Long id, @RequestBody Job updatedJob){
        boolean updated = jobService.updateJob(id,updatedJob);
        if (updated)
            return new ResponseEntity<>("Job Updated Successfully",HttpStatus.OK);

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
//    private List<Job> jobs = new ArrayList<>();
//
//    @GetMapping("/jobs")
//    public List<Job> findAll(){
//        return jobs;
//
//    }
//
//    @PostMapping("/jobs")
//    public String createJob(@RequestBody Job job){
//        jobs.add(job);
//        return "Job added Successfully";
    }

