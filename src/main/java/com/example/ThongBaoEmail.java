package com.example;

public class ThongBaoEmail implements Observer {
    @Override
    public void update(SanPham sanPham, int soLuong) {
        System.out.println("Email: Sản phẩm " + sanPham.getTen() + " sắp hết! Còn: " + soLuong);
    }
}