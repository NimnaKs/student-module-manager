package com.example.smm.dao;

import com.example.smm.model.Module;
import com.example.smm.util.DB;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ModuleDao {

    public Module create(Module m) throws SQLException {
        String sql = "INSERT INTO modules(code, title) VALUES (?, ?)";
        try (Connection con = DB.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, m.getCode());
            ps.setString(2, m.getTitle());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) m.setId(rs.getInt(1));
            }
            return m;
        }
    }

    public Module findById(int id) throws SQLException {
        String sql = "SELECT id, code, title FROM modules WHERE id = ?";
        try (Connection con = DB.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return null;
                return new Module(rs.getInt("id"), rs.getString("code"), rs.getString("title"));
            }
        }
    }

    public List<Module> findAll() throws SQLException {
        String sql = "SELECT id, code, title FROM modules ORDER BY id";
        try (Connection con = DB.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            List<Module> out = new ArrayList<>();
            while (rs.next()) {
                out.add(new Module(rs.getInt("id"), rs.getString("code"), rs.getString("title")));
            }
            return out;
        }
    }

    public List<Module> searchByTitle(String keyword) throws SQLException {
        String sql = "SELECT id, code, title FROM modules WHERE title LIKE ? ORDER BY title";
        try (Connection con = DB.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            try (ResultSet rs = ps.executeQuery()) {
                List<Module> out = new ArrayList<>();
                while (rs.next()) {
                    out.add(new Module(rs.getInt("id"), rs.getString("code"), rs.getString("title")));
                }
                return out;
            }
        }
    }

    public boolean update(Module m) throws SQLException {
        String sql = "UPDATE modules SET code = ?, title = ? WHERE id = ?";
        try (Connection con = DB.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, m.getCode());
            ps.setString(2, m.getTitle());
            ps.setInt(3, m.getId());
            return ps.executeUpdate() == 1;
        }
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM modules WHERE id = ?";
        try (Connection con = DB.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() == 1;
        }
    }
}
