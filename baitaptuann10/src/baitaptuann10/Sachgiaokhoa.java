package baitaptuann10;

import java.util.Scanner;

public class Sachgiaokhoa extends Sach {
    private String tinhtrang; 

    public Sachgiaokhoa() {
    }

    public Sachgiaokhoa(String masach, String tensach, String ngaysanxuat, String nhaxuatban,
                        double dongia, int soluong, String tinhtrang) {
        super(masach, tensach, ngaysanxuat, nhaxuatban, dongia, soluong);
        setTinhtrang(tinhtrang);
    }

    public String getTinhtrang() {
        return tinhtrang;
    }

    public void setTinhtrang(String tinhtrang) {
        if (tinhtrang == null || (!"mới".equalsIgnoreCase(tinhtrang.trim())
                && !"moi".equalsIgnoreCase(tinhtrang.trim())
                && !"cũ".equalsIgnoreCase(tinhtrang.trim())
                && !"cu".equalsIgnoreCase(tinhtrang.trim()))) {
            throw new IllegalArgumentException("Tình trạng chỉ nhận Mới/Moi hoặc Cũ/Cu!");
        }
        this.tinhtrang = tinhtrang.trim();
    }

    @Override
    public double thanhtien() {
        if ("mới".equalsIgnoreCase(tinhtrang) || "moi".equalsIgnoreCase(tinhtrang)) {
            return getSoluong() * getDongia();
        }
        if ("cũ".equalsIgnoreCase(tinhtrang) || "cu".equalsIgnoreCase(tinhtrang)) {
            return getSoluong() * getDongia() * 0.5;
        }
        return 0;
    }

    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);
        while (true) {
            try {
                System.out.print("Nhập tình trạng (Moi/Cu): ");
                setTinhtrang(sc.nextLine());
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("Lỗi: " + e.getMessage());
            }
        }
    }

    @Override
    public String toString() {
        return "[SGK] " + super.toString() + " | Tình trạng: " + tinhtrang;
    }
}