package com.vcube.elmsapp01.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.elmsapp01.entity.LeaveRequest;
import com.vcube.elmsapp01.service.LeaveService;

import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/leaves")
public class LeaveController {

    @Autowired
    private LeaveService service;

    @PostMapping
    public LeaveRequest apply(@RequestBody LeaveRequest leave) {
        return service.applyLeave(leave);
    }

    @PutMapping("/approve/{id}")
    public LeaveRequest approve(@PathVariable Long id) {
        return service.approveLeave(id);
    }
}

