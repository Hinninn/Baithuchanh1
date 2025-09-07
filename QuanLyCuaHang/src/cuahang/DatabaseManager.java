package cuahang;

import java.sql.*;
import java.util.*;

public class DatabaseManager {
    private static final String URL = "jdbc:mysql://localhost:3306/quanlycuahang";
    private static final String USER = "root";
    private static final String PASS = "";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    // Lấy tất cả sản phẩm
    public List<SanPham> getAllSanPham() {
        List<SanPham> ds = new ArrayList<>();
        String sql = "SELECT * FROM SanPham";
        try (Connection conn = getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                ds.add(new SanPham(
                        rs.getInt("id"),
                        rs.getString("ten"),
                        rs.getString("moTa"),
                        rs.getDouble("gia"),
                        rs.getInt("soLuong"),
                        rs.getString("danhMuc")
                ));
            }
        } catch (SQLException e) {
            System.out.println(" Lỗi khi lấy danh sách sản phẩm: " + e.getMessage());
        }
        return ds;
    }

    // Thêm sản phẩm
    public void themSanPham(SanPham sp) {
        String sql = "INSERT INTO SanPham (ten, moTa, gia, soLuong, danhMuc) VALUES (?,?,?,?,?)";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, sp.getTen());
            ps.setString(2, sp.getMoTa());
            ps.setDouble(3, sp.getGia());
            ps.setInt(4, sp.getSoLuong());
            ps.setString(5, sp.getDanhMuc());
            ps.executeUpdate();
            System.out.println(" Đã thêm sản phẩm: " + sp.getTen());
        } catch (SQLException e) {
            System.out.println(" Lỗi khi thêm sản phẩm: " + e.getMessage());
        }
    }

    // Cập nhật sản phẩm (mô tả, giá, số lượng)
    public void updateSanPham(int id, String moTa, double gia, int soLuong) {
        String sql = "UPDATE SanPham SET moTa=?, gia=?, soLuong=? WHERE id=?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, moTa);
            ps.setDouble(2, gia);
            ps.setInt(3, soLuong);
            ps.setInt(4, id);
            int rows = ps.executeUpdate();
            if (rows > 0) System.out.println("✅ Đã cập nhật sản phẩm ID: " + id);
            else System.out.println("⚠ Không tìm thấy sản phẩm để cập nhật!");
        } catch (SQLException e) {
            System.out.println(" Lỗi khi cập nhật sản phẩm: " + e.getMessage());
        }
    }

    // Cập nhật số lượng riêng
    public void capNhatSoLuong(int id, int soLuong) {
        String sql = "UPDATE SanPham SET soLuong=? WHERE id=?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, soLuong);
            ps.setInt(2, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(" Lỗi khi cập nhật số lượng: " + e.getMessage());
        }
    }
}
