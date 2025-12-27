// package com.examly.springapp.service;

// public class UserService {
    
// }
package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Department;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.DepartmentRepository;
import com.examly.springapp.repository.UserRepository;

@Service
public class UserService {
  @Autowired
  UserRepository repo;

  @Autowired
  DepartmentRepository departmentRepository;

  public User addUser(User s){
    if(s.getDepartment()!=null ){
    Department d=departmentRepository.findById((int) s.getDepartment().getDepartmentId()).orElseThrow();
    s.setDepartment(d);}
    return repo.save(s);
  }

  public List<User> getAllUser(){
    return repo.findAll();
  }


  public User getUserById(long id) {
    return repo.findById(id).orElse(null);
  }

  public User updateUser(long id, User s) {
  java.util.Optional<User> existing = repo.findById(id);
  if (existing.isPresent()) {
    User snew = existing.get();
    if (s.getUsername() != null) snew.setUsername(s.getUsername());
    if (s.getEmail() != null) snew.setEmail(s.getEmail());
    if (s.getRole() != null) snew.setRole(s.getRole());
    if (s.getPhoneNumber() != null) snew.setPhoneNumber(s.getPhoneNumber());
    if (s.getDepartment() != null) snew.setDepartment(s.getDepartment());
    if (s.getPassword() != null) snew.setPassword(s.getPassword());
    return repo.save(snew);
  }
  throw new RuntimeException("User not found");

}
}
