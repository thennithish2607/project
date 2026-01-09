package com.example.moneytracker.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

@Entity
public class Transaction {
 @Id
 @GeneratedValue
 private Long id;

 @NotNull
 private Double amount;

 private String type;
 private String description;

 @ManyToOne
 private User user;

 public Double getAmount(){return amount;}
 public void setAmount(Double a){amount=a;}
 public String getType(){return type;}
 public void setType(String t){type=t;}
 public String getDescription(){return description;}
 public void setDescription(String d){description=d;}
 public void setUser(User u){user=u;}
}