CREATE DATABASE IF NOT EXISTS employment_app CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE employment_app;

CREATE TABLE IF NOT EXISTS Applicant (
  applicant_id INT AUTO_INCREMENT PRIMARY KEY,
  full_name VARCHAR(50) NOT NULL,
  address VARCHAR(255) NOT NULL,
  phone CHAR(10) NOT NULL,
  email VARCHAR(120) NOT NULL,
  gender ENUM('Male','Female','Other') NOT NULL,
  highest_education ENUM('Masters','Bachelors','College Diploma') NOT NULL
);

CREATE TABLE IF NOT EXISTS Employment (
  employment_id INT AUTO_INCREMENT PRIMARY KEY,
  desired_position VARCHAR(100) NOT NULL,
  available_date DATE NOT NULL,
  desired_salary DECIMAL(10,2) NOT NULL
);

CREATE TABLE IF NOT EXISTS EmploymentApplication (
  application_id INT AUTO_INCREMENT PRIMARY KEY,
  applicant_id INT NOT NULL,
  employment_id INT NOT NULL,
  legally_authorized BOOLEAN NOT NULL,
  relatives_in_company BOOLEAN NOT NULL,
  further_explanation VARCHAR(500),
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_applicant FOREIGN KEY (applicant_id) REFERENCES Applicant(applicant_id),
  CONSTRAINT fk_employment FOREIGN KEY (employment_id) REFERENCES Employment(employment_id)
);
