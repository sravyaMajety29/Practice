package com.example.demo.service;

import com.example.demo.exception.DuplicateProductException;
import com.example.demo.exception.ProductNotFoundException;
import com.example.demo.model.Employee;
import com.example.demo.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public List<Employee> getEmployees() {
        return employeeRepository.findAll();
    }

    @Override
    public Optional<Employee> getEmpById(Long empId) {
        return employeeRepository.findById(empId);
    }

    @Override
    public Employee addEmployee(Employee employee) {
        // Business rule: reject duplicate employee email
        employeeRepository.findByEmail(employee.empEmail())
                .ifPresent(e -> { throw new DuplicateProductException(employee.empEmail()); });
        return employeeRepository.save(employee);
    }

    @Override
    public Employee updateEmployee(Employee employee) {
        // Business rule: employee must exist
        employeeRepository.findById(employee.empId())
                .orElseThrow(() -> new ProductNotFoundException(employee.empId()));
        return employeeRepository.update(employee);
    }

    @Override
    public void deleteEmployee(Long empId) {
        employeeRepository.findById(empId)
                .orElseThrow(() -> new ProductNotFoundException(empId));
        employeeRepository.deleteById(empId);
    }
}

