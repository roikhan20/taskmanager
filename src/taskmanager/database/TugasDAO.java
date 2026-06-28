package taskmanager.database;

import taskmanager.model.Tugas;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object untuk tabel tugas.
 * Mendukung operasi: tambah, baca, edit, hapus.
 */
public class TugasDAO {

    /** Menyimpan tugas baru ke database. */
    public static boolean tambah(Tugas t, String nimMahasiswa) {
        String sql = "INSERT INTO tugas (judul, deadline, prioritas, status, nim_mahasiswa) VALUES (?,?,?,?,?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, t.getJudul());
            ps.setString(2, t.getDeadline());
            ps.setString(3, t.getPrioritas());
            ps.setString(4, t.getStatus());
            ps.setString(5, nimMahasiswa);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error tambah tugas: " + e.getMessage());
            return false;
        }
    }

    /** Mengambil semua tugas milik mahasiswa tertentu. */
    public static List<Tugas> getByMahasiswa(String nimMahasiswa) {
        List<Tugas> list = new ArrayList<>();
        String sql = "SELECT * FROM tugas WHERE nim_mahasiswa = ? ORDER BY id";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nimMahasiswa);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Tugas t = new Tugas(
                        rs.getInt("id"),
                        rs.getString("judul"),
                        rs.getString("deadline"),
                        rs.getString("prioritas"),
                        rs.getString("status")
                    );
                    list.add(t);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error get tugas: " + e.getMessage());
        }
        return list;
    }

    /** Memperbarui data tugas berdasarkan ID. */
    public static boolean update(Tugas t) {
        String sql = "UPDATE tugas SET judul=?, deadline=?, prioritas=?, status=? WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, t.getJudul());
            ps.setString(2, t.getDeadline());
            ps.setString(3, t.getPrioritas());
            ps.setString(4, t.getStatus());
            ps.setInt(5, t.getId());
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error update tugas: " + e.getMessage());
            return false;
        }
    }

    /** Menghapus tugas berdasarkan ID. */
    public static boolean hapus(int id) {
        String sql = "DELETE FROM tugas WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error hapus tugas: " + e.getMessage());
            return false;
        }
    }
}
