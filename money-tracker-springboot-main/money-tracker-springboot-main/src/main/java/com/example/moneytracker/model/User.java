package com.example.moneytracker.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "users")
public class User {
 @Id
 @GeneratedValue
 private Long id;

 @NotBlank(message="Username required")
 private String username;

 @NotBlank(message="Password required")
 private String password;

 public Long getId(){return id;}
 public String getUsername(){return username;}
 public void setUsername(String u){username=u;}
 public String getPassword(){return password;}
 public void setPassword(String p){password=p;}
}