package com.example;

public class SanPham {
    private int id;
    private String ten;
    private double gia;

    public SanPham(int id, String ten, double gia) {
        this.id = id;
        this.ten = ten;
        this.gia = gia;
    }

    public int getId() { return id; }
    public String getTen() { return ten; }
    public double getGia() { return gia; }
}