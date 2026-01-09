package com.example.moneytracker.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import jakarta.servlet.http.HttpSession;
import com.example.moneytracker.model.User;
import com.example.moneytracker.service.TransactionService;

@Controller
public class DashboardController {

 @Autowired
 TransactionService service;

 @GetMapping("/dashboard")
 public String dashboard(HttpSession session,Model model){
  User u=(User)session.getAttribute("user");
  if(u==null) return "redirect:/login";
  model.addAttribute("transactions",service.getByUser(u));
  model.addAttribute("username",u.getUsername());
  return "dashboard";
 }
}