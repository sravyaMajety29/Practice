package com.example.demo.repository;

import com.example.demo.model.Employee;

import java.util.List;
import java.util.Optional;

public interface EmployeeRepository {

    List<Employee> findAll();

    Optional<Employee> findById(Long empId);

    Optional<Employee> findByEmail(String empEmail);

    Employee save(Employee employee);

    Employee update(Employee employee);

    void deleteById(Long empId);
}

