package com.example.moneytracker.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.moneytracker.model.User;

public interface UserRepository extends JpaRepository<User,Long>{
 User findByUsername(String username);
}