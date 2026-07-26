/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Chuong3.BaiTap3;

/**
 *
 * @author BMCrazyl
 */
import java.util.ArrayList;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<HinhHoc> danhSachHinh = new ArrayList<>();

        nhapDanhSach(scanner, danhSachHinh);
        hienThiDanhSach(danhSachHinh);
    }

    public static void nhapDanhSach(Scanner scanner, ArrayList<HinhHoc> danhSachHinh) {
        System.out.print("Nhập số lượng hình học: ");
        int n = Integer.parseInt(scanner.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Nhập thông tin hình thứ " + (i + 1) + " ---");
            System.out.println("Chọn loại hình: 1. Hình Tròn | 2. Hình Chữ Nhật");
            System.out.print("Lựa chọn của bạn: ");
            int loai = Integer.parseInt(scanner.nextLine());

            if (loai == 1) {
                System.out.print("Nhập bán kính: ");
                double banKinh = Double.parseDouble(scanner.nextLine());
                
                HinhHoc hinhTron = new HinhTron(banKinh);
                danhSachHinh.add(hinhTron);
                
            } else if (loai == 2) {
                System.out.print("Nhập chiều dài: ");
                double chieuDai = Double.parseDouble(scanner.nextLine());
                System.out.print("Nhập chiều rộng: ");
                double chieuRong = Double.parseDouble(scanner.nextLine());
                
                HinhHoc hinhChuNhat = new HinhChuNhat(chieuDai, chieuRong);
                danhSachHinh.add(hinhChuNhat);
                
            } else {
                System.out.println("Loại hình không hợp lệ. Vui lòng nhập lại!");
                i--; 
            }
        }
    }

    public static void hienThiDanhSach(ArrayList<HinhHoc> danhSachHinh) {
        System.out.println("\n========== THỐNG KÊ DIỆN TÍCH VÀ CHU VI ==========");
        if (danhSachHinh.isEmpty()) {
            System.out.println("Danh sách trống!");
            return;
        }

        for (HinhHoc hinh : danhSachHinh) {
            System.out.println(hinh.toString());
        }
    }
}
