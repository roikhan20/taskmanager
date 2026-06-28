package taskmanager.database;

import taskmanager.model.Mahasiswa;
import java.sql.*;


public class MahasiswaDAO {

    public static Mahasiswa login(String nim, String password) {
        String sql = "SELECT nama, nim FROM mahasiswa WHERE nim = ? AND password = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nim);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Mahasiswa(rs.getString("nama"), rs.getString("nim"));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error login: " + e.getMessage());
        }
        return null;
    }
}
