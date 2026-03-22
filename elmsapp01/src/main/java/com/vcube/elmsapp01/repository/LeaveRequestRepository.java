package com.vcube.elmsapp01.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vcube.elmsapp01.entity.LeaveRequest;

public interface LeaveRequestRepository extends JpaRepository<LeaveRequest, Long> {}
