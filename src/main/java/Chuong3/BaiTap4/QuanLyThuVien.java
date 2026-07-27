/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Chuong3.BaiTap4;

/**
 *
 * @author BMCrazyl
 */
import java.util.ArrayList;
import java.util.Scanner;

public class QuanLyThuVien {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Sach> DSachSach = new ArrayList<>();

        taoDuLieuGia(DSachSach);
        hienThiDanhSach(DSachSach);

        timKiemTheoTen(scanner, DSachSach);

        thongKeTheoNamXuatBan(DSachSach);
    }

    public static void taoDuLieuGia(ArrayList<Sach> DSach) {
        DSach.add(new Sach("S01", "Lập trình Java căn bản", "Bùi Bảo Minh", 2022));
        DSach.add(new Sach("S02", "Java nâng cao", "Lê Thái Hưng", 2022));
        DSach.add(new Sach("S03", "Học C# qua dự án thực tế", "Nguyễn Thị Ngọc Anh", 2020));
        DSach.add(new Sach("S04", "Học Java trong 21 ngày", "Phạm Hữu Bằng", 2023));
        DSach.add(new Sach("S05", "Cấu trúc dữ liệu", "Trần Công Minh", 2020));
        DSach.add(new Sach("S06", "Lập trình hướng đối tượng", "Lê Quốc Khang", 2022));
        
        System.out.println("Đã khởi tạo dữ liệu giả thành công gồm " + DSach.size() + " cuốn sách!\n");
    }

    public static void hienThiDanhSach(ArrayList<Sach> DSach) {
        System.out.println("========== DANH SÁCH THƯ VIỆN ==========");
        for (Sach s : DSach) {
            System.out.println(s.toString());
        }
    }

    public static void timKiemTheoTen(Scanner scanner, ArrayList<Sach> DSach) {
        System.out.print("\nNhập từ khóa tên sách cần tìm: ");
        String tuKhoa = scanner.nextLine().toLowerCase(); 
        
        System.out.println("--- Kết quả tìm kiếm ---");
        boolean timThay = false;
        
        for (Sach s : DSach) {
            if (s.getTenSach().toLowerCase().contains(tuKhoa)) {
                System.out.println(s.toString());
                timThay = true;
            }
        }
        
        if (!timThay) {
            System.out.println("Không tìm thấy sách nào chứa từ khóa: " + tuKhoa);
        }
    }

    public static int SSTheoNam(ArrayList<Sach> DSach, int nam) {
        int dem = 0;
        for (Sach s : DSach) {
            if (s.getNamXuatBan() == nam) {
                dem++;
            }
        }
        return dem; 
    }

    public static void thongKeTheoNamXuatBan(ArrayList<Sach> DSach) {
        System.out.println("\n========== THỐNG KÊ SÁCH THEO NĂM ==========");
        
        ArrayList<Integer> namDem = new ArrayList<>();
        
        for (Sach s : DSach) {
            int namXet = s.getNamXuatBan();
            
            if (!namDem.contains(namXet)) {
                int soLuong = SSTheoNam(DSach, namXet);
                
                System.out.println("Năm " + namXet + ": " + soLuong + " cuốn");
                
                namDem.add(namXet);
            }
        }
    }
}
