/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Chuong3.BaiTap3;

/**
 *
 * @author BMCrazyl
 */
public class HinhTron implements HinhHoc {
    private double BK;

    public HinhTron(double BK) {
        this.BK = BK;
    }

    @Override
    public double tinhDienTich() {
        return Math.PI * BK * BK;
    }

    @Override
    public double tinhChuVi() {
        return 2 * Math.PI * BK;
    }

    @Override
    public String toString() {
        return "Hình Tròn [Bán kính = " + BK + 
               " | Diện tích = " + tinhDienTich() + 
               " | Chu vi = " + tinhChuVi() + "]";
    }
}
