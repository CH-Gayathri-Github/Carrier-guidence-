-- ============================================================
-- Smart Career Guidance System - Database Schema
-- ============================================================

CREATE DATABASE IF NOT EXISTS career_guidance_db;
USE career_guidance_db;

-- ------------------------------------------------------------
-- Table: students
-- ------------------------------------------------------------
DROP TABLE IF EXISTS students;
CREATE TABLE students (
    student_id      INT AUTO_INCREMENT PRIMARY KEY,
    name            VARCHAR(100) NOT NULL,
    email           VARCHAR(100) NOT NULL UNIQUE,
    phone           VARCHAR(20),
    education_level VARCHAR(50),
    interest_area   VARCHAR(100),
    registered_on   TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ------------------------------------------------------------
-- Table: careers
-- ------------------------------------------------------------
DROP TABLE IF EXISTS careers;
CREATE TABLE careers (
    career_id          INT AUTO_INCREMENT PRIMARY KEY,
    title              VARCHAR(100) NOT NULL,
    field              VARCHAR(100) NOT NULL,
    required_skills    VARCHAR(255) NOT NULL,   -- comma separated keywords
    education_required VARCHAR(100),
    avg_salary         DECIMAL(10,2),
    growth_prospect    VARCHAR(50)
);

-- Index to speed up lookups/filtering by field (SQL optimization)
CREATE INDEX idx_careers_field ON careers(field);

-- ------------------------------------------------------------
-- Table: career_recommendations (logs every recommendation given)
-- ------------------------------------------------------------
DROP TABLE IF EXISTS career_recommendations;
CREATE TABLE career_recommendations (
    recommendation_id INT AUTO_INCREMENT PRIMARY KEY,
    student_id         INT NOT NULL,
    career_id          INT NOT NULL,
    match_score         INT NOT NULL,
    recommended_on      TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (student_id) REFERENCES students(student_id) ON DELETE CASCADE,
    FOREIGN KEY (career_id) REFERENCES careers(career_id) ON DELETE CASCADE
);

-- ------------------------------------------------------------
-- Sample career data
-- ------------------------------------------------------------
INSERT INTO careers (title, field, required_skills, education_required, avg_salary, growth_prospect) VALUES
('Software Developer', 'Software Development', 'Programming, Problem Solving, Analytical Thinking, Math', 'B.Tech/B.E in CS or related', 850000.00, 'High'),
('Data Scientist', 'Data Science', 'Math, Analytical Thinking, Programming, Statistics', 'B.Tech/M.Sc in CS, Stats, or Math', 1100000.00, 'Very High'),
('Web Developer', 'Web Development', 'Programming, Creativity, Design, Problem Solving', 'Any Bachelor degree + coding skills', 700000.00, 'High'),
('UI/UX Designer', 'Design', 'Creativity, Design, Communication, Problem Solving', 'Any Bachelor degree / Design diploma', 650000.00, 'High'),
('Cybersecurity Analyst', 'Cybersecurity', 'Analytical Thinking, Networking, Programming, Problem Solving', 'B.Tech in CS/IT or certifications', 950000.00, 'Very High'),
('Network Engineer', 'Networking', 'Networking, Analytical Thinking, Problem Solving', 'B.Tech in CS/IT/ECE', 600000.00, 'Moderate'),
('Database Administrator', 'Database Management', 'Programming, Analytical Thinking, Math, Problem Solving', 'B.Tech in CS/IT', 750000.00, 'Moderate'),
('Technical Writer', 'Content', 'Writing, Communication, Analytical Thinking', 'Any Bachelor degree', 500000.00, 'Moderate'),
('Project Manager', 'Management', 'Leadership, Communication, Problem Solving, Analytical Thinking', 'Any Bachelor degree + experience', 1200000.00, 'High'),
('Digital Marketer', 'Marketing', 'Communication, Creativity, Writing, Analytical Thinking', 'Any Bachelor degree', 550000.00, 'High'),
('Mobile App Developer', 'Software Development', 'Programming, Creativity, Problem Solving, Design', 'B.Tech in CS or related', 800000.00, 'High'),
('Business Analyst', 'Management', 'Analytical Thinking, Communication, Math, Problem Solving', 'Any Bachelor degree', 700000.00, 'High');
