package com.vcube.elmsapp01.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.elmsapp01.entity.LeaveBalance;
import com.vcube.elmsapp01.repository.LeaveBalanceRepository;

import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/balance")
public class LeaveBalanceController {

    @Autowired
    private LeaveBalanceRepository repo;

    @PostMapping
    public LeaveBalance setBalance(@RequestBody LeaveBalance balance) {
        return repo.save(balance);
    }
}
