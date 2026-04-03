package com.example;

public class ThongBaoApp implements Observer {
    @Override
    public void update(SanPham sanPham, int soLuong) {
        System.out.println("App: Sản phẩm " + sanPham.getTen() + " sắp hết! Còn: " + soLuong);
    }
}