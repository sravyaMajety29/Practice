package com.example.demo.controller;

import com.example.demo.model.Employee;
import com.example.demo.service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @GetMapping("/employees")
    public List<Employee> getEmployees() {
        return service.getEmployees();
    }

    @GetMapping("/employee/{empId}")
    public ResponseEntity<Employee> getEmpById(@PathVariable Long empId) {
        return service.getEmpById(empId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/employee")
    public Employee addEmployee(@RequestBody Employee employee) {
        return service.addEmployee(employee);
    }

    @PutMapping("/employee/{empId}")
    public Employee updateEmployee(@PathVariable Long empId, @RequestBody Employee employee) {
        return service.updateEmployee(new Employee(empId, employee.empName(), employee.empEmail(), employee.empPhone(), employee.empSalary()));
    }

    @DeleteMapping("/employee/{empId}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long empId) {
        service.deleteEmployee(empId);
        return ResponseEntity.noContent().build();
    }
}

