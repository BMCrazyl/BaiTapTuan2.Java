/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Chuong3.BaiTap1;

/**
 *
 * @author BMCrazyl
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class Program {

    // 1. Hàm main - Nơi điều phối chương trình
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<SanPham> SP1 = new ArrayList<>();

        // Gọi lần lượt các hàm chức năng
        nhapDanhSach(scanner, SP1);
        
        sapXepGiamDan(SP1);
        
        System.out.println("\n========== DANH SÁCH SAU KHI SẮP XẾP GIẢM DẦN ==========");
        hienThiDanhSach(SP1);
        
        timSanPhamGiaCaoNhat(SP1);
    }

    // 2. Hàm Nhập danh sách sản phẩm
    public static void nhapDanhSach(Scanner scanner, ArrayList<SanPham> SP1) {
        System.out.print("Nhập số lượng sản phẩm: ");
        int n = Integer.parseInt(scanner.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Nhập thông tin sản phẩm thứ " + (i + 1) + " ---");
            
            System.out.print("Nhập mã sản phẩm: ");
            String ma = scanner.nextLine();
            
            System.out.print("Nhập tên sản phẩm: ");
            String ten = scanner.nextLine();
            
            System.out.print("Nhập giá sản phẩm: ");
            double gia = Double.parseDouble(scanner.nextLine());
            
            SanPham sp = new SanPham(ma, ten, gia);
            SP1.add(sp);
        }
    }

    // Hàm sắp xếp giảm dần
    public static void sapXepGiamDan(ArrayList<SanPham> SP1) {
        Collections.sort(SP1, new Comparator<SanPham>() {
            @Override
            public int compare(SanPham sp1, SanPham sp2) {
                if (sp1.getGia() < sp2.getGia()) {
                    return 1;
                } else if (sp1.getGia() > sp2.getGia()) {
                    return -1;
                } else {
                    return 0;
                }
            }
        });
    }

    // Hàm hiển thị danh sách
    public static void hienThiDanhSach(ArrayList<SanPham> SP1) {
        if (SP1.isEmpty()) {
            System.out.println("Danh sách sản phẩm trống!");
            return;
        }
        for (SanPham sp : SP1) {
            System.out.println(sp.toString());
        }
    }

    // Hàm tìm sản phẩm giá cao nhất
    public static void timSanPhamGiaCaoNhat(ArrayList<SanPham> SP1) {
        if (SP1.size() > 0) {
            SanPham spMax = SP1.get(0); 
            
            for (SanPham sp : SP1) {
                if (sp.getGia() > spMax.getGia()) {
                    spMax = sp;
                }
            }
            
            System.out.println("\n========== SẢN PHẨM CÓ GIÁ CAO NHẤT ==========");
            System.out.println(spMax.toString());
        } else {
            System.out.println("\nKhông có sản phẩm nào để tìm!");
        }
    }
}
