package com.example.moneytracker.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import com.example.moneytracker.model.*;

public interface TransactionRepository extends JpaRepository<Transaction,Long>{
 List<Transaction> findByUser(User user);
}