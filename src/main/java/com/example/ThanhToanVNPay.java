package com.example;

public class ThanhToanVNPay implements ThanhToan {
    @Override
    public boolean thanhToan(double soTien) {
        System.out.println("Thanh toán VNPay: " + soTien);
        return true;
    }

    public String taoURLThanhToan() {
        return "https://vnpay.vn/pay";
    }
}