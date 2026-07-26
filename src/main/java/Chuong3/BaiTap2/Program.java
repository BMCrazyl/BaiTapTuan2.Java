/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Chuong3.BaiTap2;

/**
 *
 * @author BMCrazyl
 */
import java.util.ArrayList;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<NhanVien> NV1 = new ArrayList<>();

        nhapDanhSach(scanner, NV1);
        hienThiDanhSach(NV1);
    }

    public static void nhapDanhSach(Scanner scanner, ArrayList<NhanVien> NV1) {
        System.out.print("Nhập số lượng nhân viên: ");
        int n = Integer.parseInt(scanner.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Nhập thông tin nhân viên thứ " + (i + 1) + " ---");
            System.out.println("Chọn loại nhân viên: 1. Văn phòng | 2. Sản xuất");
            System.out.print("Lựa chọn của bạn: ");
            int loai = Integer.parseInt(scanner.nextLine());

            System.out.print("Nhập họ tên: ");
            String hoTen = scanner.nextLine();

            System.out.print("Nhập lương cơ bản: ");
            double luongCoBan = Double.parseDouble(scanner.nextLine());

            if (loai == 1) {
                System.out.print("Nhập số ngày làm việc: ");
                int soNgay = Integer.parseInt(scanner.nextLine());
                
                NhanVien nv = new NhanVienVanPhong(hoTen, luongCoBan, soNgay);
                NV1.add(nv);
                
            } else if (loai == 2) {
                System.out.print("Nhập số sản phẩm: ");
                int soSP = Integer.parseInt(scanner.nextLine());
                
                NhanVien nv = new NhanVienSanXuat(hoTen, luongCoBan, soSP);
                NV1.add(nv);
                
            } else {
                System.out.println("Loại không hợp lệ. Vui lòng thử lại!");
                i--; 
            }
        }
    }

    public static void hienThiDanhSach(ArrayList<NhanVien> NV1) {
        System.out.println("\nDANH SÁCH NHÂN VIÊN VÀ TIỀN LƯƠNG");
        if (NV1.size() == 0) {
            System.out.println("Danh sách trống!");
            return;
        }
        
        for (NhanVien nv : NV1) {
            nv.hienThiThongTin();
        }
    }
}
