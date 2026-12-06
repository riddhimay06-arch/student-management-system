package com.example.demo.repositories;

import com.example.demo.models.Result;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ResultRepo extends JpaRepository<Result, Integer> {
    List<Result> findAllByUserId(int userId);
}
