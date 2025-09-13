package dao;

import model.Student;
import db.DB;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    public boolean insert(Student s) {
        String sql = "INSERT INTO students(id, full_name, dob, major, gpa, class_code) VALUES(?,?,?,?,?,?)";
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, s.getId());
            ps.setString(2, s.getFullName());
            ps.setDate(3, Date.valueOf(s.getDob()));
            ps.setString(4, s.getMajor());
            ps.setDouble(5, s.getGpa());
            ps.setString(6, s.getClassCode());
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            System.out.println("Lỗi insert: " + e.getMessage());
            return false;
        }
    }

    public boolean update(Student s) {
        String sql = "UPDATE students SET full_name=?, dob=?, major=?, gpa=?, class_code=? WHERE id=?";
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, s.getFullName());
            ps.setDate(2, Date.valueOf(s.getDob()));
            ps.setString(3, s.getMajor());
            ps.setDouble(4, s.getGpa());
            ps.setString(5, s.getClassCode());
            ps.setString(6, s.getId());
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            System.out.println("Lỗi update: " + e.getMessage());
            return false;
        }
    }

    public boolean delete(String id) {
        String sql = "DELETE FROM students WHERE id=?";
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            System.out.println("Lỗi delete: " + e.getMessage());
            return false;
        }
    }

    public List<Student> findAll() { return query("SELECT * FROM students"); }

    public List<Student> findByClass(String classCode) {
        String sql = "SELECT * FROM students WHERE class_code=?";
        return query(sql, classCode);
    }

    public List<Student> findByMajor(String major) {
        String sql = "SELECT * FROM students WHERE major=?";
        return query(sql, major);
    }

    public List<Student> findByBirthMonth(int month) {
        String sql = "SELECT * FROM students WHERE MONTH(dob)=?";
        return query(sql, month);
    }

    public List<Student> findAllOrderByGpaDesc() {
        String sql = "SELECT * FROM students ORDER BY gpa DESC";
        return query(sql);
    }

    private List<Student> query(String sql, Object... params) {
        List<Student> list = new ArrayList<>();
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            for (int i = 0; i < params.length; i++) ps.setObject(i + 1, params[i]);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Student s = new Student(
                            rs.getString("id"),
                            rs.getString("full_name"),
                            rs.getDate("dob").toLocalDate(),
                            rs.getString("major"),
                            rs.getDouble("gpa"),
                            rs.getString("class_code")
                    );
                    list.add(s);
                }
            }
        } catch (SQLException e) {
            System.out.println("Lỗi query: " + e.getMessage());
        }
        return list;
    }
}
