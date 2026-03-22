package com.vcube.elmsapp01.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.elmsapp01.entity.LeaveBalance;
import com.vcube.elmsapp01.entity.LeaveRequest;
import com.vcube.elmsapp01.repository.LeaveBalanceRepository;
import com.vcube.elmsapp01.repository.LeaveRequestRepository;

@Service
public class LeaveService {

    @Autowired
    private LeaveRequestRepository leaveRepo;

    @Autowired
    private LeaveBalanceRepository balanceRepo;

    public LeaveRequest applyLeave(LeaveRequest leave) {
        leave.setStatus("Pending");
        return leaveRepo.save(leave);
    }

    public LeaveRequest approveLeave(Long id) {

        LeaveRequest leave = leaveRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Leave not found"));

        leave.setStatus("Approved");

        Long empId = leave.getEmployee().getId();

        LeaveBalance balance = balanceRepo.findById(empId)
                .orElseThrow(() -> new RuntimeException("Leave balance not found"));

        balance.setUsedLeaves(balance.getUsedLeaves() + 1);
        balance.setRemainingLeaves(balance.getRemainingLeaves() - 1);

        balanceRepo.save(balance);

        return leaveRepo.save(leave);
    }
}
