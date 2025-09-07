package cuahang;

import java.util.*;

public class QuanLySanPham {
    private static final DatabaseManager db = new DatabaseManager();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            menu();
            int chon = sc.nextInt();
            sc.nextLine();

            switch (chon) {
                case 1 -> hienThiTatCa();
                case 2 -> capNhatSanPham(sc);
                case 3 -> hienThiTheoDanhMuc(sc);
                case 4 -> tinhTongGiaTriTonKho();
                case 5 -> giamGiaSanPham(sc);
                case 6 -> datHang(sc);
                case 7 -> hienThiTheoGia(sc);
                case 8 -> themSanPham(sc);
                case 0 -> {
                    System.out.println(" Thoát chương trình!");
                    return;
                }
                default -> System.out.println(" Lựa chọn không hợp lệ!");
            }
        }
    }

    private static void menu() {
        System.out.println("\n===== MENU QUẢN LÝ SẢN PHẨM =====");
        System.out.println("1. Hiển thị danh sách sản phẩm");
        System.out.println("2. Cập nhật sản phẩm (giá, mô tả, số lượng)");
        System.out.println("3. Hiển thị sản phẩm theo danh mục");
        System.out.println("4. Tính tổng giá trị tồn kho theo danh mục");
        System.out.println("5. Giảm giá sản phẩm");
        System.out.println("6. Đặt hàng");
        System.out.println("7. Hiển thị sản phẩm theo khoảng giá");
        System.out.println("8. Thêm sản phẩm mới");
        System.out.println("0. Thoát");
        System.out.print(" Chọn: ");
    }

    private static void hienThiTatCa() {
        var ds = db.getAllSanPham();
        if (ds.isEmpty()) System.out.println(" Chưa có sản phẩm!");
        else ds.forEach(System.out::println);
    }

    private static void capNhatSanPham(Scanner sc) {
        System.out.print("Nhập ID sản phẩm: ");
        int id = sc.nextInt(); sc.nextLine();
        System.out.print("Mô tả mới: ");
        String moTa = sc.nextLine();
        System.out.print("Giá mới: ");
        double gia = sc.nextDouble();
        System.out.print("Số lượng mới: ");
        int soLuong = sc.nextInt();

        db.updateSanPham(id, moTa, gia, soLuong);
    }

    private static void hienThiTheoDanhMuc(Scanner sc) {
        var all = db.getAllSanPham();
        if (all.isEmpty()) {
            System.out.println(" Chưa có sản phẩm nào!");
            return;
        }
        Set<String> danhMucs = new HashSet<>();
        all.forEach(sp -> danhMucs.add(sp.getDanhMuc()));
        System.out.println(" Các danh mục: " + danhMucs);

        System.out.print("Nhập danh mục cần tìm: ");
        String dm = sc.nextLine().trim();
        var ketQua = all.stream().filter(sp -> sp.getDanhMuc().equalsIgnoreCase(dm)).toList();

        if (ketQua.isEmpty()) System.out.println(" Không tìm thấy sản phẩm trong danh mục: " + dm);
        else ketQua.forEach(System.out::println);
    }

    private static void tinhTongGiaTriTonKho() {
        var tongGiaTri = new HashMap<String, Double>();
        for (SanPham sp : db.getAllSanPham()) {
            tongGiaTri.put(sp.getDanhMuc(),
                    tongGiaTri.getOrDefault(sp.getDanhMuc(), 0.0) + sp.getGia() * sp.getSoLuong());
        }
        tongGiaTri.forEach((dm, tong) ->
                System.out.println("Danh mục: " + dm + " | Tổng giá trị tồn kho: " + tong));
    }

    private static void giamGiaSanPham(Scanner sc) {
        System.out.print("Nhập ID sản phẩm: ");
        int id = sc.nextInt();
        System.out.print("Nhập % giảm giá: ");
        double giam = sc.nextDouble();

        db.getAllSanPham().stream()
                .filter(sp -> sp.getId() == id)
                .findFirst()
                .ifPresentOrElse(sp -> {
                    double giaMoi = sp.getGia() * (1 - giam / 100);
                    db.updateSanPham(id, sp.getMoTa(), giaMoi, sp.getSoLuong());
                    System.out.println(" Giảm giá thành công!");
                }, () -> System.out.println(" Không tìm thấy sản phẩm với ID: " + id));
    }

    private static void datHang(Scanner sc) {
        System.out.print("Nhập ID sản phẩm: ");
        int id = sc.nextInt();
        System.out.print("Số lượng đặt: ");
        int sl = sc.nextInt();

        db.getAllSanPham().stream()
                .filter(sp -> sp.getId() == id)
                .findFirst()
                .ifPresentOrElse(sp -> {
                    if (sl > sp.getSoLuong()) {
                        System.out.println(" Số lượng đặt vượt quá tồn kho!");
                    } else {
                        double tongTien = sp.getGia() * sl;
                        db.capNhatSoLuong(id, sp.getSoLuong() - sl);
                        System.out.println(" Đặt hàng thành công. Tổng tiền: " + tongTien);
                    }
                }, () -> System.out.println(" Không tìm thấy sản phẩm với ID: " + id));
    }

    private static void hienThiTheoGia(Scanner sc) {
        System.out.print("Nhập giá thấp nhất: ");
        double min = sc.nextDouble();
        System.out.print("Nhập giá cao nhất: ");
        double max = sc.nextDouble();

        var ketQua = db.getAllSanPham().stream()
                .filter(sp -> sp.getGia() >= min && sp.getGia() <= max).toList();

        if (ketQua.isEmpty()) System.out.println(" Không có sản phẩm nào trong khoảng giá!");
        else ketQua.forEach(System.out::println);
    }

    private static void themSanPham(Scanner sc) {
        System.out.print("Tên sản phẩm: ");
        String ten = sc.nextLine();
        System.out.print("Mô tả: ");
        String moTa = sc.nextLine();
        System.out.print("Giá: ");
        double gia = sc.nextDouble();
        System.out.print("Số lượng: ");
        int soLuong = sc.nextInt(); sc.nextLine();
        System.out.print("Danh mục: ");
        String danhMuc = sc.nextLine();

        db.themSanPham(new SanPham(0, ten, moTa, gia, soLuong, danhMuc));
    }
}
