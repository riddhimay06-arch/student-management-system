package com.example.demo.controllers;

import com.example.demo.dto.PaymentDto;
import com.example.demo.models.Payment;
import com.example.demo.models.User;
import com.example.demo.repositories.PaymentRepo;
import com.example.demo.repositories.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
public class PaymentController
{
    @Autowired
    UserRepo userRepo;

    @Autowired
    PaymentRepo paymentRepo;

    @PostMapping("/pay")
    public String pay(@RequestBody PaymentDto p)
    {
        User user = userRepo.findById(p.getId())
                .orElseThrow(()->new RuntimeException("user not found"));

        double pending = user.getTotalFee() - user.getPaidFee();

        if(p.getAmount() <= 0)
        {
            return "invalid amount";
        }
        if(p.getAmount() > pending)
        {
            return "amount is more than the pending fee";
        }

        user.setPaidFee(user.getPaidFee() + p.getAmount());
        userRepo.save(user);

        Payment p1 = new Payment();
        p1.setAmount(p.getAmount());
        p1.setPendingFee(pending - p.getAmount());
        p1.setDescription("rs "+p.getAmount()+" fee paid successfully");
        p1.setUserId(p.getId());
        paymentRepo.save(p1);

        return "payment recorded successfully";
    }
    @GetMapping("/payments/{id}")
    public List<Payment> getPayments(@PathVariable int id)
    {
        return paymentRepo.findAllByUserId(id);
    }

}
