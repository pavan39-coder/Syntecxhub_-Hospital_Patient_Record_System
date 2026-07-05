CREATE DATABASE IF NOT EXISTS hospitaldb;
USE hospitaldb;

CREATE TABLE users(
 user_id INT PRIMARY KEY AUTO_INCREMENT,
 username VARCHAR(50) UNIQUE NOT NULL,
 password VARCHAR(255) NOT NULL,
 role VARCHAR(20) NOT NULL
);

INSERT INTO users(username,password,role)
VALUES ('admin','admin123','ADMIN');

CREATE TABLE patients(
 patient_id INT PRIMARY KEY AUTO_INCREMENT,
 name VARCHAR(100),
 age INT,
 gender VARCHAR(20),
 contact VARCHAR(20),
 address VARCHAR(255),
 blood_group VARCHAR(10),
 disease VARCHAR(100),
 medical_history TEXT
);