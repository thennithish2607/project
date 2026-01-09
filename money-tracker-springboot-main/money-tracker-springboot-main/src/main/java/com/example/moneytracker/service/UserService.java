package com.example.moneytracker.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.moneytracker.repository.UserRepository;
import com.example.moneytracker.model.User;

@Service
public class UserService {

 @Autowired
 UserRepository repo;

 public User login(String u,String p){
  User user=repo.findByUsername(u);
  if(user!=null && user.getPassword().equals(p)) return user;
  return null;
 }

 public void save(User user){
  repo.save(user);
 }
}