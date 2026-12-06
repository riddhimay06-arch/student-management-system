package com.example.demo.controllers;

import com.example.demo.dto.DisplayDto;
import com.example.demo.dto.LoginDto;
import com.example.demo.dto.UpdateDto;
import com.example.demo.models.History;
import com.example.demo.models.User;
import com.example.demo.repositories.HistoryRepo;
import com.example.demo.repositories.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")

public class UserController
{
    @Autowired
    UserRepo userRepo;

    @Autowired
    HistoryRepo historyRepo;

    @PostMapping("/register")
    public String register(@RequestBody User user)
    {
        userRepo.save(user);
        return "registered successfully";
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginDto u)
    {
        User user = userRepo.findByUsername(u.getUsername());

        if(user == null)
        {
            return "user not found";
        }
        if(!u.getPassword().equals(user.getPassword()))
        {
            return "incorrect password";
        }
        if(!u.getRole().equals(user.getRole()))
        {
            return "incorrect role";
        }
        return String.valueOf(user.getId());
    }

    @GetMapping("/get-details/{id}")
    public DisplayDto display(@PathVariable int id)
    {
        User user = userRepo.findById(id)
                .orElseThrow(()->new RuntimeException("user not found"));
        DisplayDto d = new DisplayDto();
        d.setName(user.getName());
        d.setCourse(user.getCourse());
        d.setEmail(user.getEmail());
        d.setPhone(user.getPhone());
        d.setPaidFee(user.getPaidFee());
        d.setRollNo(user.getRollNo());
        d.setTotalFee(user.getTotalFee());
        d.setPendingFee(user.getTotalFee() - user.getPaidFee());

        return d;
    }

    @PostMapping("/update")
    public String update(@RequestBody UpdateDto obj)
    {
        User user = userRepo.findById(obj.getId())
                .orElseThrow(()->new RuntimeException("user not found"));

        if(obj.getKey().equals("name"))
        {
            if(user.getName().equalsIgnoreCase(obj.getValue()))
            {
                return "name cannot be the same";
            }
            user.setName(obj.getValue()); //changes name in database (updates)
        }
        else if(obj.getKey().equals("password"))
        {
            if(user.getPassword().equalsIgnoreCase(obj.getValue()))
            {
                return "password cannot be the same";
            }
            user.setPassword(obj.getValue());
        }
        else if(obj.getKey().equals("email"))
        {
            if(user.getEmail().equalsIgnoreCase(obj.getValue()))
            {
                return "email cannot be the same";
            }

            User user2 = userRepo.findByEmail(obj.getValue());
            if(user2 != null)
            {
                return "email already exists";
            }
            user.setEmail(obj.getValue());
        }
        else if(obj.getKey().equals("phone"))
        {
            if(user.getPhone().equalsIgnoreCase(obj.getValue()))
            {
                return "phone cannot be the same";
            }
            user.setPhone(obj.getValue());
        }
        else
        {
            return "invalid key";
        }
        userRepo.save(user);
        return "update successful";
    }
    @GetMapping("/users")
    public List<User> getAllUsers(@RequestParam String sortBy,@RequestParam String order)
    {
        Sort sort;

        if(order.equals("desc"))
        {
            sort = Sort.by(sortBy).descending();
        }
        else
        {
            sort = Sort.by(sortBy).ascending();
        }
        return userRepo.findAllByRole("student", sort);
    }

    @GetMapping("/users/{keyword}")
    public List<User> searchUser(@PathVariable String keyword)
    {
        return userRepo.findAllByNameContainingIgnoreCaseAndRole(keyword, "student");
    }

    @PostMapping("/add/{adminId}")
    public String addUser(@RequestBody User user, @PathVariable int adminId)
    {
        user.setRole("student");
        userRepo.save(user);

        History h1 = new History();
        h1.setDescription("admin "+adminId+" added student "+user.getName());
        historyRepo.save(h1);

        return "student added successfully";
    }

    @GetMapping("/histories")
    public List<History> getHistory()
    {
        return historyRepo.findAll();
    }

    @DeleteMapping("/delete-user/{userId}/admin/{adminId}")
    public String deleteUser(@PathVariable int userId,@PathVariable int adminId)
    {
        User user = userRepo.findById(userId)
                .orElseThrow(()->new RuntimeException("user not found"));
        if(user.getTotalFee() - user.getPaidFee() > 0)
        {
            return "please clear pending fee";
        }
        History h1 = new History();
        h1.setDescription("admin "+adminId+" deleted student "+user.getName());
        historyRepo.save(h1);

        userRepo.delete(user);
        return "student deleted successfully";
    }
}
