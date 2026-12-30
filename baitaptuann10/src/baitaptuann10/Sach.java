package baitaptuann10;

import java.util.Scanner;

public abstract class Sach implements Ithantien {
    private String masach;
    private String tensach;
    private String ngaysanxuat;
    private String nhaxuatban;
    private double dongia;
    private int soluong;

    public Sach() {
    }

    public Sach(String masach, String tensach, String ngaysanxuat, String nhaxuatban, double dongia, int soluong) {
        this.masach = masach;
        this.tensach = tensach;
        this.ngaysanxuat = ngaysanxuat;
        this.nhaxuatban = nhaxuatban;
        this.dongia = dongia;
        this.soluong = soluong;
    }

    public String getMasach() {
        return masach;
    }

    public void setMasach(String masach) {
        this.masach = masach;
    }

    public String getTensach() {
        return tensach;
    }

    public void setTensach(String tensach) {
        this.tensach = tensach;
    }

    public String getNgaysanxuat() {
        return ngaysanxuat;
    }

    public void setNgaysanxuat(String ngaysanxuat) {
        this.ngaysanxuat = ngaysanxuat;
    }

    public String getNhaxuatban() {
        return nhaxuatban;
    }

    public void setNhaxuatban(String nhaxuatban) {
        this.nhaxuatban = nhaxuatban;
    }

    public double getDongia() {
        return dongia;
    }

    public void setDongia(double dongia) {
        if (dongia < 0) {
            throw new IllegalArgumentException("Đơn giá không được âm!");
        }
        this.dongia = dongia;
    }

    public int getSoluong() {
        return soluong;
    }

    public void setSoluong(int soluong) {
        if (soluong <= 0) {
            throw new IllegalArgumentException("Số lượng phải lớn hơn 0!");
        }
        this.soluong = soluong;
    }

    @Override
    public abstract double thanhtien();

    public void nhap(Scanner sc) {
        System.out.print("Nhập mã sách: ");
        this.masach = sc.nextLine().trim();

        System.out.print("Nhập tên sách: ");
        this.tensach = sc.nextLine().trim();

        System.out.print("Nhập ngày/năm sản xuất: ");
        this.ngaysanxuat = sc.nextLine().trim();

        System.out.print("Nhập nhà xuất bản: ");
        this.nhaxuatban = sc.nextLine().trim();

        setDongia(docDouble(sc, "Nhập đơn giá bán: "));
        setSoluong(docInt(sc, "Nhập số lượng: "));
    }

    public void hienthithongtin() {
        System.out.println(this.toString());
    }

    @Override
    public String toString() {
        return String.format(
                "Mã: %s | Tên: %s | NSX: %s | NXB: %s | Giá: %.2f | SL: %d | Thành tiền: %.2f",
                masach, tensach, ngaysanxuat, nhaxuatban, dongia, soluong, thanhtien()
        );
    }

    protected static int docInt(Scanner sc, String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số nguyên hợp lệ!");
            }
        }
    }

    protected static double docDouble(Scanner sc, String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số thực hợp lệ!");
            }
        }
    }
}