# Smart Career Guidance System

A console-based Java application that uses JDBC and MySQL to recommend
careers to students based on their skills/interests, and manages
student & career records (CRUD).

## Tech Stack
- Java (Core Java, OOP, Collections)
- JDBC
- MySQL

## Project Structure
```
SmartCareerGuidanceSystem/
├── database/
│   └── schema.sql              -> creates DB, tables, sample career data
├── lib/
│   └── (put mysql-connector-j-x.x.x.jar here)
└── src/
    ├── Student.java             -> Student model
    ├── Career.java               -> Career model
    ├── DBConnection.java        -> JDBC connection manager
    ├── StudentDAO.java          -> Student CRUD (database management)
    ├── CareerDAO.java           -> Career CRUD (database management)
    ├── RecommendationEngine.java -> career matching/recommendation logic
    └── Main.java                 -> console menu / entry point
```

## Setup

### 1. Create the database
Open MySQL and run:
```bash
mysql -u root -p < database/schema.sql
```
This creates the `career_guidance_db` database with `students`, `careers`,
and `career_recommendations` tables, plus 12 sample careers.

### 2. Download the MySQL JDBC driver
Download **MySQL Connector/J** (`mysql-connector-j-x.x.x.jar`) from
https://dev.mysql.com/downloads/connector/j/ and place the `.jar` file
inside the `lib/` folder.

### 3. Update database credentials
In `src/DBConnection.java`, change:
```java
private static final String DB_USER = "root";
private static final String DB_PASSWORD = "your_mysql_password";
```
to match your local MySQL username/password.

### 4. Compile
From the project's root folder:
```bash
javac -d bin -cp "lib/mysql-connector-j-x.x.x.jar" src/*.java
```

### 5. Run
- **Windows:**
  ```bash
  java -cp "bin;lib/mysql-connector-j-x.x.x.jar" Main
  ```
- **Mac/Linux:**
  ```bash
  java -cp "bin:lib/mysql-connector-j-x.x.x.jar" Main
  ```

## How to use
1. Register as a student (option 1) — note your Student ID.
2. Choose option 5, enter your Student ID, then pick your top skills
   from the listed options (e.g. `1,3,5`).
3. The system scores every career in the database by how many of your
   chosen skills match its required skills, and shows your top 3 matches.
4. Use options 6/7 to view or add careers (admin-side database management).

## How the recommendation logic works
- Each career has a `required_skills` field (comma-separated keywords).
- `RecommendationEngine.computeMatchScore()` compares the student's chosen
  skills against each career's required skills and counts overlaps.
- Careers are sorted by score (highest overlap first); the top 3 are shown.
- Every recommendation given is logged to `career_recommendations` for
  record-keeping/analytics.

## Possible extensions (good for interview talking points)
- Add weighting so rarer/more important skills count for more.
- Add a simple Swing or JavaFX GUI on top of the same DAO classes.
- Add an admin login so only authorized users can add/edit careers.
