package com.example.smm.dao;

import com.example.smm.model.Student;
import com.example.smm.util.DB;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDao {

    public Student create(Student s) throws SQLException {
        String sql = "INSERT INTO students(name, email) VALUES (?, ?)";
        try (Connection con = DB.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, s.getName());
            ps.setString(2, s.getEmail());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) s.setId(rs.getInt(1));
            }
            return s;
        }
    }

    public Student findById(int id) throws SQLException {
        String sql = "SELECT id, name, email FROM students WHERE id = ?";
        try (Connection con = DB.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return null;
                return new Student(rs.getInt("id"), rs.getString("name"), rs.getString("email"));
            }
        }
    }

    public List<Student> findAll() throws SQLException {
        String sql = "SELECT id, name, email FROM students ORDER BY id";
        try (Connection con = DB.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            List<Student> out = new ArrayList<>();
            while (rs.next()) {
                out.add(new Student(rs.getInt("id"), rs.getString("name"), rs.getString("email")));
            }
            return out;
        }
    }

    public List<Student> searchByName(String keyword) throws SQLException {
        String sql = "SELECT id, name, email FROM students WHERE name LIKE ? ORDER BY name";
        try (Connection con = DB.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            try (ResultSet rs = ps.executeQuery()) {
                List<Student> out = new ArrayList<>();
                while (rs.next()) {
                    out.add(new Student(rs.getInt("id"), rs.getString("name"), rs.getString("email")));
                }
                return out;
            }
        }
    }

    public boolean update(Student s) throws SQLException {
        String sql = "UPDATE students SET name = ?, email = ? WHERE id = ?";
        try (Connection con = DB.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, s.getName());
            ps.setString(2, s.getEmail());
            ps.setInt(3, s.getId());
            return ps.executeUpdate() == 1;
        }
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM students WHERE id = ?";
        try (Connection con = DB.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() == 1;
        }
    }
}
