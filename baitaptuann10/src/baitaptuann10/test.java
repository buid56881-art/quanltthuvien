package baitaptuann10;

import java.io.IOException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DSSach ds = new DSSach();
        String fileName = "SACH.TXT";

        int chon;
        do {
            System.out.println("\n--- MENU QUẢN LÝ SÁCH ---");
            System.out.println("1. Thêm SGK | 2. Thêm STK | 3. Hiển thị | 4. Tìm");
            System.out.println("5. Xóa | 6. Cập nhật | 7. Tổng tiền & TK | 8. TB đơn giá STK");
            System.out.println("9. Xuất SGK theo NXB | 10. Ghi file | 11. Đọc file | 0. Thoát");
            chon = Sach.docInt(sc, "Chọn: ");

            try {
                switch (chon) {
                    case 1 -> {
                        Sachgiaokhoa sgk = new Sachgiaokhoa();
                        sgk.nhap(sc);
                        ds.themSach(sgk);
                        System.out.println("Thêm SGK thành công!");
                    }
                    case 2 -> {
                        Sachthamkhao stk = new Sachthamkhao();
                        stk.nhap(sc);
                        ds.themSach(stk);
                        System.out.println("Thêm STK thành công!");
                    }
                    case 3 -> ds.hienThiDS();
                    case 4 -> {
                        System.out.print("Nhập mã cần tìm: ");
                        ds.timKiemTheoMa(sc.nextLine().trim()).hienthithongtin();
                    }
                    case 5 -> {
                        System.out.print("Nhập mã cần xóa: ");
                        ds.xoaTheoMa(sc.nextLine().trim());
                        System.out.println("Đã xóa.");
                    }
                    case 6 -> {
                        System.out.print("Nhập mã cần cập nhật: ");
                        ds.capNhatTheoMa(sc.nextLine().trim(), sc);
                        System.out.println("Đã cập nhật.");
                    }
                    case 7 -> ds.thongKe();
                    case 8 -> System.out.printf("TB đơn giá STK: %.2f%n", ds.trungBinhDonGiaSTK());
                    case 9 -> {
                        System.out.print("Nhập NXB: ");
                        ds.xuatSGKTheoNXB(sc.nextLine().trim());
                    }
                    case 10 -> {
                        ds.ghiFile(fileName);
                        System.out.println("Đã ghi file: " + fileName);
                    }
                    case 11 -> {
                        ds.docFile(fileName);
                        System.out.println("Đã đọc xong file " + fileName);
                        ds.hienThiDS();
                    }
                    case 0 -> System.out.println("Thoát chương trình.");
                    default -> System.out.println("Lựa chọn không hợp lệ.");
                }
            } catch (IllegalArgumentException | NoSuchElementException | IOException e) {
                System.out.println("Lỗi: " + e.getMessage());
            }
        } while (chon != 0);

        sc.close();
    }
}