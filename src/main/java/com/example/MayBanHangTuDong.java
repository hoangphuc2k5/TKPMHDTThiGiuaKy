package com.example;

public class MayBanHangTuDong {
    private KhoHang khoHang;
    private SanPham sanPhamHienTai;

    public MayBanHangTuDong(KhoHang khoHang) {
        this.khoHang = khoHang;
    }

    public void chonSanPham(SanPham sp) {
        if (khoHang.kiemTraTonKho(sp)) {
            sanPhamHienTai = sp;
            System.out.println("Đã chọn: " + sp.getTen());
        } else {
            System.out.println("Hết hàng!");
        }
    }

    public void xuLyThanhToan(ThanhToan thanhToan) {
        if (sanPhamHienTai == null) {
            System.out.println("Chưa chọn sản phẩm!");
            return;
        }

        boolean success = thanhToan.thanhToan(sanPhamHienTai.getGia());

        if (success) {
            System.out.println("Thanh toán thành công!");
            khoHang.capNhatTonKho(sanPhamHienTai, 1);
        } else {
            System.out.println("Thanh toán thất bại!");
        }
    }
}