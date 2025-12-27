// package com.examly.springapp.service;

// import com.examly.springapp.model.JobApplication;
// import com.examly.springapp.repository.JobApplicationRepository;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Service;

// import java.util.List;
// import java.util.Optional;

// @Service
// public class JobApplicationServiceImpl implements JobApplicationService {

//   @Autowired
//   private JobApplicationRepository jobApplicationRepository;

//   @Override
//   public JobApplication createJobApplication(JobApplication jobApplication) {
//     return jobApplicationRepository.save(jobApplication);
//   }

//   @Override
//   public List<JobApplication> getAllJobApplications() {
//     return jobApplicationRepository.findAll();
//   }

//   @Override
//   public Optional<JobApplication> getJobApplicationById(Long id) {
//     return jobApplicationRepository.findById(id);
//   }

//   @Override
//   public Optional<JobApplication> updateJobApplication(Long id, JobApplication jobApplication) {
//     return jobApplicationRepository.findById(id).map(existing -> {
//       existing.setCoverLetter(jobApplication.getCoverLetter());
//       existing.setResumeUrl(jobApplication.getResumeUrl());
//       existing.setStatus(jobApplication.getStatus());
//       existing.setPriority(jobApplication.getPriority());
//       existing.setApplicationDate(jobApplication.getApplicationDate());
//       existing.setCandidate(jobApplication.getCandidate());
//       existing.setJobPosition(jobApplication.getJobPosition());
//       return jobApplicationRepository.save(existing);
//     });
//   }

//   @Override
//   public void deleteJobApplication(Long id) {
//     jobApplicationRepository.deleteById(id);
//   }
// }
