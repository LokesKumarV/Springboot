package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.JobApplication;
import com.examly.springapp.model.JobPosition;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.JobApplicationRepository;
import com.examly.springapp.repository.JobPositionRepository;
import com.examly.springapp.repository.UserRepository;

@Service
public class JobApplicationService {
  @Autowired
  JobApplicationRepository repo;

  @Autowired
  JobPositionRepository repop;

  @Autowired
  UserRepository repou;

  public JobApplication posting(JobApplication obj) {
    if(obj.getJobPosition()!=null){
      JobPosition p=repop.findById(obj.getJobPosition().getPositionId()).orElseThrow();
      obj.setJobPosition(p);
    }
    if(obj.getUser()!=null){
      User u=repou.findById(obj.getUser().getUserId()).orElseThrow();
      obj.setUser(u);
    }
    return repo.save(obj);
  }

  public Optional<JobApplication> gettingById(int id) {
    
    Optional<JobApplication> application = repo.findById(id);
    return application; 
  }

  public JobApplication putting(int id,JobApplication obj) {
    return repo.save(obj);
  }

  public void deleting( int id) {
    repo.deleteById(id);
  }

  public List<JobApplication> getAllJobApplications() {
    repo.deleteAll();
    return repo.findAll();
  }
}
