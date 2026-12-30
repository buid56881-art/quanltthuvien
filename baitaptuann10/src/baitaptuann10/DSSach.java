package baitaptuann10;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class DSSach {
    private final ArrayList<Sach> ds = new ArrayList<>();

    public boolean themSach(Sach s) {
        if (s == null || s.getMasach() == null || s.getMasach().isBlank()) {
            throw new IllegalArgumentException("Mã sách không hợp lệ!");
        }
        if (timKiemTheoMaSilent(s.getMasach()) != null) {
            throw new IllegalArgumentException("Mã sách '" + s.getMasach() + "' đã tồn tại!");
        }
        ds.add(s);
        return true;
    }

    public void hienThiDS() {
        if (ds.isEmpty()) {
            System.out.println("Danh sách trống.");
            return;
        }
        for (Sach s : ds) {
            s.hienthithongtin();
        }
    }

    private Sach timKiemTheoMaSilent(String maSach) {
        for (Sach s : ds) {
            if (s.getMasach().equalsIgnoreCase(maSach)) {
                return s;
            }
        }
        return null;
    }

    public Sach timKiemTheoMa(String maSach) {
        Sach s = timKiemTheoMaSilent(maSach);
        if (s == null) {
            throw new NoSuchElementException("Không tìm thấy sách có mã: " + maSach);
        }
        return s;
    }

    public boolean xoaTheoMa(String maSach) {
        Sach s = timKiemTheoMa(maSach);
        ds.remove(s);
        return true;
    }

    public boolean capNhatTheoMa(String maSach, Scanner sc) {
        Sach s = timKiemTheoMa(maSach);

        System.out.print("Tên sách mới: ");
        s.setTensach(sc.nextLine().trim());
        System.out.print("Nhà xuất bản mới: ");
        s.setNhaxuatban(sc.nextLine().trim());
        System.out.print("Ngày/năm xuất bản mới: ");
        s.setNgaysanxuat(sc.nextLine().trim());
        s.setDongia(Sach.docDouble(sc, "Đơn giá mới: "));
        s.setSoluong(Sach.docInt(sc, "Số lượng mới: "));

        if (s instanceof Sachgiaokhoa sgk) {
            System.out.print("Tình trạng mới (Moi/Cu): ");
            sgk.setTinhtrang(sc.nextLine());
        } else if (s instanceof Sachthamkhao stk) {
            stk.setThue(Sach.docDouble(sc, "Thuế mới: "));
        }
        return true;
    }

    public double tinhTongThanhTien() {
        double tong = 0;
        for (Sach s : ds) {
            tong += s.thanhtien();
        }
        return tong;
    }

    public void thongKe() {
        int sgk = 0, stk = 0;
        double tienSgk = 0, tienStk = 0;
        for (Sach s : ds) {
            if (s instanceof Sachgiaokhoa) {
                sgk++;
                tienSgk += s.thanhtien();
            } else if (s instanceof Sachthamkhao) {
                stk++;
                tienStk += s.thanhtien();
            }
        }
        System.out.printf("SGK: %d (%.2f) | STK: %d (%.2f) | Tổng: %d (%.2f)%n",
                sgk, tienSgk, stk, tienStk, ds.size(), tinhTongThanhTien());
    }

    public double trungBinhDonGiaSTK() {
        int count = 0;
        double sum = 0;
        for (Sach s : ds) {
            if (s instanceof Sachthamkhao) {
                sum += s.getDongia();
                count++;
            }
        }
        return count == 0 ? 0 : sum / count;
    }

    public void xuatSGKTheoNXB(String nxb) {
        boolean found = false;
        for (Sach s : ds) {
            if (s instanceof Sachgiaokhoa && s.getNhaxuatban().equalsIgnoreCase(nxb)) {
                s.hienthithongtin();
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không có SGK nào của NXB: " + nxb);
        }
    }

    public void ghiFile(String tenFile) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(tenFile))) {
            for (Sach s : ds) {
                if (s instanceof Sachgiaokhoa sgk) {
                    bw.write(String.join("|",
                            "SGK",
                            sgk.getMasach(),
                            sgk.getTensach(),
                            sgk.getNhaxuatban(),
                            sgk.getNgaysanxuat(),
                            String.valueOf(sgk.getDongia()),
                            String.valueOf(sgk.getSoluong()),
                            sgk.getTinhtrang()));
                } else if (s instanceof Sachthamkhao stk) {
                    bw.write(String.join("|",
                            "STK",
                            stk.getMasach(),
                            stk.getTensach(),
                            stk.getNhaxuatban(),
                            stk.getNgaysanxuat(),
                            String.valueOf(stk.getDongia()),
                            String.valueOf(stk.getSoluong()),
                            String.valueOf(stk.getThue())));
                }
                bw.newLine();
            }
        }
    }

    public void docFile(String tenFile) throws IOException {
        File f = new File(tenFile);
        if (!f.exists()) {
            throw new IOException("Không tìm thấy file: " + tenFile);
        }

        ArrayList<Sach> temp = new ArrayList<>();
        int lineNo = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                lineNo++;
                if (line.isBlank()) continue;

                String[] parts = line.split("\\|");
                if (parts.length < 8) {
                    System.out.println("Bỏ qua dòng " + lineNo + " (thiếu cột): " + line);
                    continue;
                }
                try {
                    String loai = parts[0].trim();
                    String ma = parts[1].trim();
                    String ten = parts[2].trim();
                    String nxb = parts[3].trim();
                    String ngay = parts[4].trim();
                    double gia = Double.parseDouble(parts[5].trim());
                    int sl = Integer.parseInt(parts[6].trim());

                    Sach s;
                    if ("SGK".equalsIgnoreCase(loai)) {
                        s = new Sachgiaokhoa(ma, ten, ngay, nxb, gia, sl, parts[7].trim());
                    } else if ("STK".equalsIgnoreCase(loai)) {
                        double thue = Double.parseDouble(parts[7].trim());
                        s = new Sachthamkhao(ma, ten, ngay, nxb, gia, sl, thue);
                    } else {
                        System.out.println("Bỏ qua dòng " + lineNo + " (loại không hợp lệ): " + loai);
                        continue;
                    }
                    temp.add(s);
                } catch (IllegalArgumentException e) {
                    System.out.println("Bỏ qua dòng " + lineNo + " (dữ liệu lỗi): " + e.getMessage());
                }
            }
        }

        ds.clear();
        ds.addAll(temp);
    }
}