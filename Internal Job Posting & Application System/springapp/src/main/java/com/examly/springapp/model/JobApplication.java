
package com.examly.springapp.model;

import java.time.LocalDateTime;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
@Entity
public class JobApplication {
 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private int applicationId;
 private String coverLetter;
 private String resumeUrl;
 private String status;
 private String priority;
 private LocalDateTime applicationDate;
 
 @ManyToOne(targetEntity = User.class,cascade = CascadeType.ALL)
 @JoinColumn(name="UserId" )
 private User user;

 @ManyToOne(cascade = CascadeType.ALL,targetEntity=JobPosition.class)
 @JoinColumn(name="positionId")
 private JobPosition jobPosition;

 public int getApplicationId() {
  return applicationId;
 }

 public void setApplicationId(int applicationId) {
  this.applicationId = applicationId;
 }

 public String getCoverLetter() {
  return coverLetter;
 }

 public void setCoverLetter(String coverLetter) {
  this.coverLetter = coverLetter;
 }

 public String getResumeUrl() {
  return resumeUrl;
 }

 public void setResumeUrl(String resumeUrl) {
  this.resumeUrl = resumeUrl;
 }

 public String getStatus() {
  return status;
 }

 public void setStatus(String status) {
  this.status = status;
 }

 public String getPriority() {
  return priority;
 }

 public void setPriority(String priority) {
  this.priority = priority;
 }

 public LocalDateTime getApplicationDate() {
  return applicationDate;
 }

 public void setApplicationDate(LocalDateTime applicationDate) {
  this.applicationDate = applicationDate;
 }

 public User getUser() {
  return user;
 }

 public void setUser(User user) {
  this.user = user;
 }

 public JobPosition getJobPosition() {
  return jobPosition;
 }

 public void setJobPosition(JobPosition jobPosition) {
  this.jobPosition = jobPosition;
 }

 public JobApplication() {
 }

 public JobApplication(int applicationId, String coverLetter, String resumeUrl, String status, String priority,
   LocalDateTime applicationDate, User user, JobPosition jobPosition) {
  this.applicationId = applicationId;
  this.coverLetter = coverLetter;
  this.resumeUrl = resumeUrl;
  this.status = status;
  this.priority = priority;
  this.applicationDate = applicationDate;
  this.user = user;
  this.jobPosition = jobPosition;
 }

 
}
