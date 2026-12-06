package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.AccessType;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class DisplayDto
{
    String name;
    String rollNo;
    String course;
    String email;
    String phone;
    double totalFee;
    double paidFee;
    double pendingFee;
}
