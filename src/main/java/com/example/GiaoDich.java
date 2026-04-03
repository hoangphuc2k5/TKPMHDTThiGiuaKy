package com.example;

public class GiaoDich {
    private int id;
    private SanPham sanPham;
    private double soTien;
    private String trangThai;

    public GiaoDich(int id, SanPham sanPham, double soTien) {
        this.id = id;
        this.sanPham = sanPham;
        this.soTien = soTien;
        this.trangThai = "PENDING";
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }
}