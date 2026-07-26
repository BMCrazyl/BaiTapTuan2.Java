/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Chuong3.BaiTap3;

/**
 *
 * @author BMCrazyl
 */
public class HinhChuNhat implements HinhHoc {
    private double CDai;
    private double CRong;

    public HinhChuNhat(double CDai, double CRong) {
        this.CDai = CDai;
        this.CRong = CRong;
    }

    @Override
    public double tinhDienTich() {
        return CDai * CRong;
    }

    @Override
    public double tinhChuVi() {
        return 2 * (CDai + CRong);
    }

    @Override
    public String toString() {
        return "Hình Chữ Nhật [Dài = " + CDai + ", Rộng = " + CRong + 
               " | Diện tích = " + tinhDienTich() + 
               " | Chu vi = " + tinhChuVi() + "]";
    }
}
