package baitaptuann10;

import java.util.ArrayList;
import java.util.Scanner;

public class test {

	public static void main(String[] args) {
		
			ArrayList<Sach> danhsach = new ArrayList<>();
			Scanner sc = new Scanner(System.in);

			System.out.println("Bạn muốn nhập loại sách nào?");
			System.out.println("1. Sách giáo khoa");
			System.out.println("2. Sách tham khảo");
			int chon = sc.nextInt();

			System.out.print("Nhập số lượng muốn thêm: ");
			int soLuongNhap = sc.nextInt();
			sc.nextLine(); 

			if (chon == 1) {
				for (int i = 0; i < soLuongNhap; i++) {
					System.out.println("--- Nhập sách giáo khoa thứ " + (i + 1) );
					Sachgiaokhoa sgk = new Sachgiaokhoa();
					sgk.nhap();
					danhsach.add(sgk);
				}
			} else if (chon == 2) {
				for (int i = 0; i < soLuongNhap; i++) {
					System.out.println("--- Nhập sách tham khảo thứ " + (i + 1) );
					Sachthamkhao stk = new Sachthamkhao();
					stk.nhap();
					danhsach.add(stk);
				}
			} else {
				System.out.println("Lựa chọn không hợp lệ!");
			}
			

			for (Sach s : danhsach) {
			    s.hienthithongtin();
			    if (s instanceof Sachgiaokhoa) {
			        System.out.println("Thành tiền: " + ((Sachgiaokhoa) s).thanhtien());
			    } else if (s instanceof Sachthamkhao) {
			        System.out.println("Thành tiền: " + ((Sachthamkhao) s).thanhtien());
			    }
			    System.out.println("------------------------");
			}
			System.out.println("Tổng thành tiền tất cả: " + tinhTongTatCa(danhsach));

			sc.close();
			
			}
	public static double tinhTongTatCa(ArrayList<Sach> danhsach) {
		double tong = 0;
		for (Sach s : danhsach) {
			tong += s.thanhtien();
		}
		return tong;
		
		}
}
	    
	
	

	


