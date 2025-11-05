import java.sql.*;
import java.util.*;

public class StudentDAO {
    private Connection conn;

    public StudentDAO() throws Exception {
        conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/studentdb", "root", "password");
    }

    public void addStudent(Student s) throws Exception {
        String sql = "INSERT INTO students VALUES (?, ?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, s.getId());
        ps.setString(2, s.getName());
        ps.setInt(3, s.getAge());
        ps.setString(4, s.getGrade());
        ps.executeUpdate();
    }

    public void viewStudents() throws Exception {
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM students");
        while (rs.next()) {
            System.out.println(rs.getInt(1) + " | " + rs.getString(2) + " | " +
                               rs.getInt(3) + " | " + rs.getString(4));
        }
    }

    public void deleteStudent(int id) throws Exception {
        PreparedStatement ps = conn.prepareStatement("DELETE FROM students WHERE id = ?");
        ps.setInt(1, id);
        ps.executeUpdate();
    }

    public void updateStudent(int id, String grade) throws Exception {
        PreparedStatement ps = conn.prepareStatement("UPDATE students SET grade = ? WHERE id = ?");
        ps.setString(1, grade);
        ps.setInt(2, id);
        ps.executeUpdate();
    }
}
