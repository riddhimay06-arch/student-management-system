package com.example.demo.controllers;

import com.example.demo.models.Result;
import com.example.demo.models.User;
import com.example.demo.repositories.ResultRepo;
import com.example.demo.repositories.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")

public class ResultController
{
    @Autowired
    UserRepo userRepo;

    @Autowired
    ResultRepo resultRepo;

    @PostMapping("/add-result")
    public String addResult(@RequestBody Result r)
    {
        User user = userRepo.findById(r.getUserId())
                .orElseThrow(()->new RuntimeException("user not found"));
        if(r.getSubject() == null)
        {
            return "subject is required";
        }
        if(r.getSemester() < 1)
        {
            return "invalid semester";
        }
        if(r.getMaxMarks() <= 0)
        {
            return "invalid maximum marks";
        }
        if(r.getMarks() < 0 || r.getMarks() > r.getMaxMarks())
        {
            return "marks must be between 0 and maximum marks";
        }

        resultRepo.save(r);
        return "result added successfully for "+user.getName();
    }
    @GetMapping("/results/{userId}")
    public List<Result> getResults(@PathVariable int userId)
    {
        return resultRepo.findAllByUserId(userId);
    }
}
