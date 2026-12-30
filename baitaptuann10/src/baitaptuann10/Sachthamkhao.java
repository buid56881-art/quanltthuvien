package baitaptuann10;

import java.util.Scanner;

public class Sachthamkhao extends Sach {
    private double thue;

    public Sachthamkhao() {
    }

    public Sachthamkhao(String masach, String tensach, String ngaysanxuat, String nhaxuatban,
                         double dongia, int soluong, double thue) {
        super(masach, tensach, ngaysanxuat, nhaxuatban, dongia, soluong);
        setThue(thue);
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) {
        if (thue < 0) {
            throw new IllegalArgumentException("Thuế không được âm!");
        }
        this.thue = thue;
    }

    @Override
    public double thanhtien() {
        return getSoluong() * getDongia() + thue;
    }

    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);
        while (true) {
            try {
                setThue(docDouble(sc, "Nhập thuế: "));
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("Lỗi: " + e.getMessage());
            }
        }
    }

    @Override
    public String toString() {
        return "[STK] " + super.toString() + " | Thuế: " + thue;
    }
}