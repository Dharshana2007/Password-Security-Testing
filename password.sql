-- Delete old database (optional)
DROP DATABASE IF EXISTS password_security;

-- Create database
CREATE DATABASE password_security;

-- Use database
USE password_security;

-- Create users table
CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(100) NOT NULL,
    password VARCHAR(255) NOT NULL,
    strength VARCHAR(20) NOT NULL
);

-- Insert sample data
INSERT INTO users (username, password, strength)
VALUES
('Dharshana', 'Password@123', 'Strong');

-- Display data
SELECT * FROM users;

-- Display table structure
DESC users;

-- Display tables
SHOW TABLES;