package com.example.demo.repositories;

import com.example.demo.models.User;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepo extends JpaRepository<User, Integer>
{

    User findByUsername(String username);

    User findByEmail(String value);

    List<User> findAllByRole(String student, Sort sort);

    List<User> findAllByNameContainingIgnoreCaseAndRole(String keyword, String student);
}
