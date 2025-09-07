USE smm_db;

INSERT INTO students(name, email) VALUES
('Alice Perera', 'alice@example.com'),
('Nimal Silva', 'nimal@example.com');

INSERT INTO modules(code, title) VALUES
('CS101', 'Intro to CS'),
('MA201', 'Discrete Math');

INSERT INTO student_module(student_id, module_id) VALUES (1,1),(1,2),(2,1);
