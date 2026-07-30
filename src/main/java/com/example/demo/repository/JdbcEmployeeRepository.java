package com.example.demo.repository;

import com.example.demo.model.Employee;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

@Repository
public class JdbcEmployeeRepository implements EmployeeRepository {

    private final JdbcTemplate jdbc;

    public JdbcEmployeeRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    // RowMapper lambda — defined once, reused everywhere
    private final RowMapper<Employee> employeeRowMapper = (rs, rowNum) -> new Employee(
            rs.getLong("emp_id"),
            rs.getString("emp_name"),
            rs.getString("emp_email"),
            rs.getString("emp_phone"),
            rs.getDouble("emp_salary")
    );

    @Override
    public List<Employee> findAll() {
        return jdbc.query("SELECT * FROM employee ORDER BY emp_id", employeeRowMapper);
    }

    @Override
    public Optional<Employee> findById(Long empId) {
        var results = jdbc.query(
                "SELECT * FROM employee WHERE emp_id = ?",
                employeeRowMapper,
                empId
        );
        return results.stream().findFirst();
    }

    @Override
    public Optional<Employee> findByEmail(String empEmail) {
        var results = jdbc.query(
                "SELECT * FROM employee WHERE emp_email = ?",
                employeeRowMapper,
                empEmail
        );
        return results.stream().findFirst();
    }

    @Override
    public Employee save(Employee employee) {
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbc.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(
                    "INSERT INTO employee (emp_name, emp_email, emp_phone, emp_salary) VALUES (?, ?, ?, ?)",
                    Statement.RETURN_GENERATED_KEYS
            );
            ps.setString(1, employee.empName());
            ps.setString(2, employee.empEmail());
            ps.setString(3, employee.empPhone());
            ps.setDouble(4, employee.empSalary());
            return ps;
        }, keyHolder);
        Number key = keyHolder.getKey();
        Long id = key != null ? key.longValue() : null;
        return new Employee(id, employee.empName(), employee.empEmail(), employee.empPhone(), employee.empSalary());
    }

    @Override
    public Employee update(Employee employee) {
        jdbc.update(
                "UPDATE employee SET emp_name = ?, emp_email = ?, emp_phone = ?, emp_salary = ? WHERE emp_id = ?",
                employee.empName(),
                employee.empEmail(),
                employee.empPhone(),
                employee.empSalary(),
                employee.empId()
        );
        return employee;
    }

    @Override
    public void deleteById(Long empId) {
        jdbc.update("DELETE FROM employee WHERE emp_id = ?", empId);
    }
}

