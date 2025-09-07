package com.example.smm.dao;

import com.example.smm.model.Module;
import com.example.smm.util.DB;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentDao {

    public void enrollStudentInModules(int studentId, List<Integer> moduleIds) throws SQLException {
        String sql = "INSERT IGNORE INTO student_module(student_id, module_id) VALUES (?, ?)";
        try (Connection con = DB.getInstance().getConnection()) {
            con.setAutoCommit(false);
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                for (Integer mid : moduleIds) {
                    ps.setInt(1, studentId);
                    ps.setInt(2, mid);
                    ps.addBatch();
                }
                ps.executeBatch();
                con.commit();
            } catch (SQLException e) {
                con.rollback();
                throw e;
            } finally {
                con.setAutoCommit(true);
            }
        }
    }

    public void unenroll(int studentId, int moduleId) throws SQLException {
        String sql = "DELETE FROM student_module WHERE student_id = ? AND module_id = ?";
        try (Connection con = DB.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            ps.setInt(2, moduleId);
            ps.executeUpdate();
        }
    }

    public List<Module> listModulesOfStudent(int studentId) throws SQLException {
        String sql = "SELECT m.id, m.code, m.title " +
                     "FROM modules m JOIN student_module sm ON m.id = sm.module_id " +
                     "WHERE sm.student_id = ? ORDER BY m.title";
        try (Connection con = DB.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                List<Module> out = new ArrayList<>();
                while (rs.next()) {
                    out.add(new Module(rs.getInt("id"), rs.getString("code"), rs.getString("title")));
                }
                return out;
            }
        }
    }
}
