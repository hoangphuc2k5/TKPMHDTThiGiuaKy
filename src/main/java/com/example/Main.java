package com.example;

public class Main {
    public static void main(String[] args) {
        // Tạo sản phẩm
        SanPham coca = new SanPham(1, "Coca", 10000);

        // Kho hàng
        KhoHang kho = new KhoHang();
        kho.themSanPham(coca, 3);

        // Đăng ký observer
        kho.dangKy(new ThongBaoEmail());
        kho.dangKy(new ThongBaoApp());

        // Máy bán hàng
        MayBanHangTuDong may = new MayBanHangTuDong(kho);

        // Chọn sản phẩm
        may.chonSanPham(coca);

        // Thanh toán bằng Strategy
        ThanhToan thanhToan = new ThanhToanVNPay(); // đổi sang MoMo dễ dàng
        may.xuLyThanhToan(thanhToan);

        // Mua thêm để trigger Observer
        may.xuLyThanhToan(thanhToan);
    }
}