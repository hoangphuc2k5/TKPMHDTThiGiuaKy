package com.example;

public class ThanhToanMoMo implements ThanhToan {
    @Override
    public boolean thanhToan(double soTien) {
        System.out.println("Thanh toán MoMo: " + soTien);
        return true;
    }

    public String taoQRThanhToan() {
        return "QR-MOMO-CODE";
    }
}