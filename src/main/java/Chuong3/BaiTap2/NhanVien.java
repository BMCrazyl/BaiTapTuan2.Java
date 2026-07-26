/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Chuong3.BaiTap2;

/**
 *
 * @author BMCrazyl
 */
public abstract class NhanVien {
    protected String hoTen;
    protected double luongCoBan;

    // Constructor
    public NhanVien(String hoTen, double luongCoBan) {
        this.hoTen = hoTen;
        this.luongCoBan = luongCoBan;
    }

    public abstract double tinhLuong();

    public void hienThiThongTin() {
        System.out.println("Họ tên: " + hoTen + " | Lương cơ bản: " + luongCoBan + " | Tổng lương: " + tinhLuong());
    }
}