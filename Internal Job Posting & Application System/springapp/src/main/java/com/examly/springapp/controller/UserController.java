package com.examly.springapp.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.User;
import com.examly.springapp.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {
  @Autowired
  UserService serve;

  

  @PostMapping
  public ResponseEntity<User> addUser(@RequestBody User user){
     return new ResponseEntity<>(serve.addUser(user),HttpStatus.CREATED);
   }
 

  @GetMapping
  public ResponseEntity<List<User>> getAllUser(){
   return ResponseEntity.ok(serve.getAllUser());
  }


   @GetMapping("/{id}")
   public ResponseEntity<User> getUserById(@PathVariable int id) {
     return ResponseEntity.ok(serve.getUserById(id));
   }
  

   @PutMapping("/{id}")
  public ResponseEntity<User> updateUser(@PathVariable long id,@RequestBody User s){
   try{
    User snew=serve.updateUser(id,s);
    return ResponseEntity.status(HttpStatus.OK).body(snew);
   }
   catch(Exception e){
    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
   }
  }
}
