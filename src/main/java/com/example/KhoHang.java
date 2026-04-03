package com.example;

import java.util.*;

public class KhoHang {
    private Map<SanPham, Integer> soLuong = new HashMap<>();
    private List<Observer> observers = new ArrayList<>();

    public void themSanPham(SanPham sp, int sl) {
        soLuong.put(sp, sl);
    }

    public boolean kiemTraTonKho(SanPham sp) {
        return soLuong.getOrDefault(sp, 0) > 0;
    }

    public void capNhatTonKho(SanPham sp, int sl) {
        int current = soLuong.getOrDefault(sp, 0);
        soLuong.put(sp, current - sl);

        if (soLuong.get(sp) <= 2) { // ngưỡng sắp hết
            thongBaoObserver(sp);
        }
    }

    public void dangKy(Observer o) {
        observers.add(o);
    }

    public void huyDangKy(Observer o) {
        observers.remove(o);
    }

    public void thongBaoObserver(SanPham sp) {
        int sl = soLuong.get(sp);
        for (Observer o : observers) {
            o.update(sp, sl);
        }
    }
}