package com.java_challeng.repository;

import com.java_challeng.model.EmployeeModel;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;


@Repository
public interface EmployeeRepository extends JpaRepository<EmployeeModel, Long> {
}

