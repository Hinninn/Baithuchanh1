package cuahang;

public class SanPham {
    private int id;
    private String ten;
    private String moTa;
    private double gia;
    private int soLuong;
    private String danhMuc;

    public SanPham(int id, String ten, String moTa, double gia, int soLuong, String danhMuc) {
        this.id = id;
        this.ten = ten;
        this.moTa = moTa;
        this.gia = gia;
        this.soLuong = soLuong;
        this.danhMuc = danhMuc;
    }

    public int getId() { return id; }
    public String getTen() { return ten; }
    public String getMoTa() { return moTa; }
    public double getGia() { return gia; }
    public int getSoLuong() { return soLuong; }
    public String getDanhMuc() { return danhMuc; }

    public void setMoTa(String moTa) { this.moTa = moTa; }
    public void setGia(double gia) { this.gia = gia; }
    public void setSoLuong(int soLuong) { this.soLuong = soLuong; }

    @Override
    public String toString() {
        return String.format("[ID:%d] %s | Giá: %.2f | SL:%d | Danh mục:%s | Mô tả:%s",
                id, ten, gia, soLuong, danhMuc, moTa);
    }
}
