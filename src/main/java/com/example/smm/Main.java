package com.example.smm;

import com.example.smm.dao.EnrollmentDao;
import com.example.smm.dao.ModuleDao;
import com.example.smm.dao.StudentDao;
import com.example.smm.model.Module;
import com.example.smm.model.Student;
import com.example.smm.util.Validation;

import java.sql.SQLException;
import java.util.*;

public class Main {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        StudentDao studentDao = new StudentDao();
        ModuleDao moduleDao = new ModuleDao();
        EnrollmentDao enrollmentDao = new EnrollmentDao();

        while (true) {
            System.out.println("\n=== Student-Module Manager ===");
            System.out.println("1) Create student");
            System.out.println("2) List students");
            System.out.println("3) Search students by name");
            System.out.println("4) Update student");
            System.out.println("5) Delete student");
            System.out.println("6) Create module");
            System.out.println("7) List modules");
            System.out.println("8) Search modules by title");
            System.out.println("9) Update module");
            System.out.println("10) Delete module");
            System.out.println("11) Enroll student into modules (transaction)");
            System.out.println("12) List modules of a student");
            System.out.println("0) Exit");
            System.out.print("Choose: ");

            String choice = sc.nextLine().trim();
            try {
                switch (choice) {
                    case "1": createStudent(studentDao); break;
                    case "2": listStudents(studentDao); break;
                    case "3": searchStudents(studentDao); break;
                    case "4": updateStudent(studentDao); break;
                    case "5": deleteStudent(studentDao); break;
                    case "6": createModule(moduleDao); break;
                    case "7": listModules(moduleDao); break;
                    case "8": searchModules(moduleDao); break;
                    case "9": updateModule(moduleDao); break;
                    case "10": deleteModule(moduleDao); break;
                    case "11": enroll(enrollmentDao); break;
                    case "12": listModulesOfStudent(enrollmentDao); break;
                    case "0": System.out.println("Bye!"); return;
                    default: System.out.println("Invalid option.");
                }
            } catch (IllegalArgumentException iae) {
                System.out.println("Validation error: " + iae.getMessage());
            } catch (SQLException se) {
                System.out.println("DB error: " + se.getMessage());
            }
        }
    }

    private static void createStudent(StudentDao dao) throws SQLException {
        System.out.print("Name: ");
        String name = Validation.requireNonBlank(sc.nextLine(), "Name");
        System.out.print("Email: ");
        String email = Validation.validateEmail(sc.nextLine());
        Student s = dao.create(new Student(name, email));
        System.out.println("Created: " + s);
    }

    private static void listStudents(StudentDao dao) throws SQLException {
        dao.findAll().forEach(System.out::println);
    }

    private static void searchStudents(StudentDao dao) throws SQLException {
        System.out.print("Keyword: ");
        String k = Validation.requireNonBlank(sc.nextLine(), "Keyword");
        dao.searchByName(k).forEach(System.out::println);
    }

    private static void updateStudent(StudentDao dao) throws SQLException {
        int id = readInt("Student ID: ");
        Student s = dao.findById(id);
        if (s == null) { System.out.println("Not found."); return; }
        System.out.print("New name (blank to keep '" + s.getName() + "'): ");
        String name = sc.nextLine().trim();
        if (!name.isEmpty()) s.setName(Validation.requireNonBlank(name, "Name"));
        System.out.print("New email (blank to keep '" + s.getEmail() + "'): ");
        String email = sc.nextLine().trim();
        if (!email.isEmpty()) s.setEmail(Validation.validateEmail(email));
        boolean ok = dao.update(s);
        System.out.println(ok ? "Updated." : "No changes.");
    }

    private static void deleteStudent(StudentDao dao) throws SQLException {
        int id = readInt("Student ID: ");
        System.out.print("Confirm delete? (y/N): ");
        if (sc.nextLine().trim().equalsIgnoreCase("y")) {
            System.out.println(dao.delete(id) ? "Deleted." : "Not found.");
        } else {
            System.out.println("Cancelled.");
        }
    }

    private static void createModule(ModuleDao dao) throws SQLException {
        System.out.print("Code: ");
        String code = Validation.validateCode(sc.nextLine());
        System.out.print("Title: ");
        String title = Validation.requireNonBlank(sc.nextLine(), "Title");
        Module m = dao.create(new Module(code, title));
        System.out.println("Created: " + m);
    }

    private static void listModules(ModuleDao dao) throws SQLException {
        dao.findAll().forEach(System.out::println);
    }

    private static void searchModules(ModuleDao dao) throws SQLException {
        System.out.print("Keyword: ");
        String k = Validation.requireNonBlank(sc.nextLine(), "Keyword");
        dao.searchByTitle(k).forEach(System.out::println);
    }

    private static void updateModule(ModuleDao dao) throws SQLException {
        int id = readInt("Module ID: ");
        Module m = dao.findById(id);
        if (m == null) { System.out.println("Not found."); return; }
        System.out.print("New code (blank to keep '" + m.getCode() + "'): ");
        String code = sc.nextLine().trim();
        if (!code.isEmpty()) m.setCode(Validation.validateCode(code));
        System.out.print("New title (blank to keep '" + m.getTitle() + "'): ");
        String title = sc.nextLine().trim();
        if (!title.isEmpty()) m.setTitle(Validation.requireNonBlank(title, "Title"));
        boolean ok = dao.update(m);
        System.out.println(ok ? "Updated." : "No changes.");
    }

    private static void deleteModule(ModuleDao dao) throws SQLException {
        int id = readInt("Module ID: ");
        System.out.print("Confirm delete? (y/N): ");
        if (sc.nextLine().trim().equalsIgnoreCase("y")) {
            System.out.println(dao.delete(id) ? "Deleted." : "Not found.");
        } else {
            System.out.println("Cancelled.");
        }
    }

    private static void enroll(EnrollmentDao dao) throws SQLException {
        int sid = readInt("Student ID: ");
        System.out.print("Module IDs (comma separated): ");
        String raw = sc.nextLine();
        String[] parts = raw.split(",");
        List<Integer> ids = new ArrayList<>();
        for (String p : parts) {
            p = p.trim();
            if (!p.isEmpty()) ids.add(Integer.parseInt(p));
        }
        if (ids.isEmpty()) throw new IllegalArgumentException("At least one module id required");
        dao.enrollStudentInModules(sid, ids);
        System.out.println("Enrollment successful (transaction committed).");
    }

    private static void listModulesOfStudent(EnrollmentDao dao) throws SQLException {
        int sid = readInt("Student ID: ");
        List<Module> modules = dao.listModulesOfStudent(sid);
        if (modules.isEmpty()) { System.out.println("No modules found."); return; }
        modules.forEach(System.out::println);
    }

    private static int readInt(String prompt) {
        System.out.print(prompt);
        String s = sc.nextLine().trim();
        if (!s.matches("^\\d+$")) throw new IllegalArgumentException("Must be a positive integer");
        return Integer.parseInt(s);
    }
}
