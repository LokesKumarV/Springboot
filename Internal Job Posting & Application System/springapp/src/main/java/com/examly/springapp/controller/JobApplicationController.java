package com.examly.springapp.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.JobApplication;
import com.examly.springapp.repository.JobApplicationRepository;
import com.examly.springapp.service.JobApplicationService;

@RestController
@RequestMapping("/api/job-applications")
public class JobApplicationController {


  @Autowired
  JobApplicationService service;


  @PostMapping
  public ResponseEntity<?> posting(@RequestBody JobApplication obj) {
    if (obj == null) {
      return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
    }
    return ResponseEntity.status( HttpStatus.CREATED).body(service.posting(obj));
  }

  @GetMapping
  public ResponseEntity<List<JobApplication>> getAllJobApplications() {
    List<JobApplication> newl=service.getAllJobApplications();
    if (newl.isEmpty()) {
      return ResponseEntity.noContent().build();
    }
    return ResponseEntity.ok(newl);
  }

  @GetMapping("/{id}")
  public ResponseEntity<?> gettingById(@PathVariable int id) {
    
    Optional<JobApplication> application = service.gettingById(id);
    if (application.isPresent()) {
      return new ResponseEntity<>(application.get(), HttpStatus.OK);
    } else {
      return new ResponseEntity<>("Job application not found", HttpStatus.NOT_FOUND);
    }
  }

  @PutMapping("/{id}")
  public ResponseEntity<JobApplication> putting(@PathVariable int id, @RequestBody JobApplication obj) {
    return new ResponseEntity<>(service.putting(id,obj), HttpStatus.OK);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleting(@PathVariable int id) {
    service.deleting(id);
    return new ResponseEntity<>(HttpStatus.OK);
  }
}


