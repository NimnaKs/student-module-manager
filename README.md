# Student Module Manager (Java 8 + MySQL)

A tiny console CRUD app with a **many-to-many** relationship between `students` and `modules`.
Includes: PreparedStatements, try-with-resources, validation, **transactional** enrollment, and a Singleton `DB` connector.

## Requirements
- Java 1.8
- Maven 3+
- MySQL 5.7+ / 8.0+

## Setup
1. Create schema/tables and seed data:
   ```bash
   mysql -u root -p < sql/schema.sql
   mysql -u root -p < sql/seed.sql   # optional
   ```

2. (Optional) Set environment variables (or edit `DB.java` defaults):
   - `DB_HOST`, `DB_PORT`, `DB_NAME`, `DB_USER`, `DB_PASS`

3. Build & run:
   ```bash
   mvn -q -e -DskipTests package
   java -jar target/student-module-manager-1.0.0.jar
   ```

## Features
- CRUD for Students and Modules
- Search by name/title
- Many-to-many via `student_module`
- Transactional enrollment (`enrollStudentInModules` uses commit/rollback)
- Input validation (non-blank, email format, code rules)
- JDBC best practices (PreparedStatement, try-with-resources)

## Assumptions
- Email is unique per student.
- Module `code` is unique, 2–20 alphanumeric chars.
