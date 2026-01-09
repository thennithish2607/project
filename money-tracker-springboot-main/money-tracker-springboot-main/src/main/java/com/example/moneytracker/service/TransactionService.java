package com.example.moneytracker.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import com.example.moneytracker.model.*;
import com.example.moneytracker.repository.TransactionRepository;

@Service
public class TransactionService {

 @Autowired
 TransactionRepository repo;

 public void save(Transaction t){repo.save(t);}
 public List<Transaction> getByUser(User u){return repo.findByUser(u);}
}