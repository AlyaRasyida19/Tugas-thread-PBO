import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;

public class ProdukDAO {

    // CREATE
    public void tambah(Produk p) throws SQLException {

        String sql = "INSERT INTO produk " +
            "(kode_produk, nama_produk, harga, warna, ukuran) " +
            "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getKodeProduk());
            ps.setString(2, p.getNamaProduk());
            ps.setBigDecimal(3, p.getHarga());
            ps.setString(4, p.getWarna());
            ps.setString(5, p.getUkuran());

            ps.executeUpdate();
        }
    }

    // READ
    public List<Produk> tampilkanSemua() throws SQLException {

        List<Produk> daftar = new ArrayList<>();
        String sql = "SELECT * FROM produk";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Produk p = new Produk(
                    rs.getInt("id"),
                    rs.getString("kode_produk"),
                    rs.getString("nama_produk"),
                    rs.getBigDecimal("harga"),
                    rs.getString("warna"),
                    rs.getString("ukuran")
                );

                daftar.add(p);
            }
        }

        return daftar;
    }

    // UPDATE
    public void ubah(Produk p) throws SQLException {

        String sql = "UPDATE produk SET " +
            "kode_produk=?, nama_produk=?, harga=?, " +
            "warna=?, ukuran=? WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getKodeProduk());
            ps.setString(2, p.getNamaProduk());
            ps.setBigDecimal(3, p.getHarga());
            ps.setString(4, p.getWarna());
            ps.setString(5, p.getUkuran());
            ps.setInt(6, p.getId());

            ps.executeUpdate();
        }
    }

    // DELETE
    public void hapus(int id) throws SQLException {

        String sql = "DELETE FROM produk WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    // TRANSACTION
    public void tambahDenganTransaksi(Produk p) throws SQLException {

        String sql = "INSERT INTO produk " +
            "(kode_produk, nama_produk, harga, warna, ukuran) " +
            "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection()) {

            conn.setAutoCommit(false);

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, p.getKodeProduk());
                ps.setString(2, p.getNamaProduk());
                ps.setBigDecimal(3, p.getHarga());
                ps.setString(4, p.getWarna());
                ps.setString(5, p.getUkuran());

                ps.executeUpdate();
                conn.commit();

            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }
}
