package com.example.demo.repo;

import com.example.demo.entity.LoginUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoginUserRepo extends JpaRepository<LoginUser,Integer> {
}
