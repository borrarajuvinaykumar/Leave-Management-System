package com.vcube.elmsapp01.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vcube.elmsapp01.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {}

