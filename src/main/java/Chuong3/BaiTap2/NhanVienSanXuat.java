/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Chuong3.BaiTap2;

/**
 *
 * @author BMCrazyl
 */
public class NhanVienSanXuat extends NhanVien {
    private int soSanPham;

    // Constructor
    public NhanVienSanXuat(String hoTen, double luongCoBan, int soSanPham) {
        super(hoTen, luongCoBan); // Gọi constructor của lớp cha
        this.soSanPham = soSanPham;
    }

    // Ghi đè phương thức tính lương
    @Override
    public double tinhLuong() {
        return luongCoBan + (soSanPham * 20000);
    }
}