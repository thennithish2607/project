package com.example.moneytracker.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import jakarta.servlet.http.HttpSession;
import com.example.moneytracker.model.*;
import com.example.moneytracker.service.TransactionService;

@Controller
public class TransactionController {

 @Autowired
 TransactionService service;

 @GetMapping("/income")
 public String income(HttpSession s){return s.getAttribute("user")==null?"redirect:/login":"income";}

 @PostMapping("/income")
 public String addIncome(@RequestParam Double amount,@RequestParam String description,HttpSession s){
  User u=(User)s.getAttribute("user");
  Transaction t=new Transaction();
  t.setAmount(amount);t.setDescription(description);t.setType("INCOME");t.setUser(u);
  service.save(t);
  return "redirect:/dashboard";
 }

 @GetMapping("/expense")
 public String expense(HttpSession s){return s.getAttribute("user")==null?"redirect:/login":"expense";}

 @PostMapping("/expense")
 public String addExpense(@RequestParam Double amount,@RequestParam String description,HttpSession s){
  User u=(User)s.getAttribute("user");
  Transaction t=new Transaction();
  t.setAmount(amount);t.setDescription(description);t.setType("EXPENSE");t.setUser(u);
  service.save(t);
  return "redirect:/dashboard";
 }
}