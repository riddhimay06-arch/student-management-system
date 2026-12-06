package com.example.demo.repositories;

import com.example.demo.models.History;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HistoryRepo extends JpaRepository<History, Integer> {
}
