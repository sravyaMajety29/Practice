CREATE TABLE IF NOT EXISTS employee (
    emp_id    BIGINT AUTO_INCREMENT PRIMARY KEY,
    emp_name  VARCHAR(255) NOT NULL,
    emp_email VARCHAR(255) NOT NULL UNIQUE,
    emp_phone VARCHAR(20),
    emp_salary DECIMAL(10, 2) NOT NULL
);
