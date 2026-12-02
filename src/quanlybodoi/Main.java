
package quanlybodoi;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        SiQuan siQuan = new SiQuan(
                "SQ001", "Nguyen Van An", LocalDate.of(1992, 5, 15),
                "Nam", "Ha Noi", "0912345678", LocalDate.of(2012, 9, 1),
                "Dai hoc", "Chi huy tham muu", 2020);

        HaSiQuan haSiQuan = new HaSiQuan(
                "HSQ001", "Tran Minh Quan", LocalDate.of(2001, 8, 20),
                "Nam", "Nam Dinh", "0987654321", LocalDate.of(2023, 2, 15),
                "Tieu doi truong bo binh", 3);

        BinhSi binhSi = new BinhSi(
                "BS001", "Do Xuan Tung", LocalDate.of(2005, 11, 2),
                "Nam", "Hung Yen", "0901234567", LocalDate.of(2026, 2, 25),
                "Nghia vu quan su", 24);

        Scanner sc = new Scanner(System.in);

        System.out.println("===== CHON DOI TUONG BO DOI =====");
        System.out.println("1. Si quan");
        System.out.println("2. Ha si quan");
        System.out.println("3. Binh si");
        System.out.println("4. Hien thi tat ca");
        System.out.print("Nhap lua chon: ");

        try {
            int luaChon = sc.nextInt();

            switch (luaChon) {
                case 1:
                    hienThiBoDoi(siQuan);
                    break;

                case 2:
                    hienThiBoDoi(haSiQuan);
                    break;

                case 3:
                    hienThiBoDoi(binhSi);
                    break;

                case 4:
                    hienThiBoDoi(siQuan);
                    hienThiBoDoi(haSiQuan);
                    hienThiBoDoi(binhSi);
                    break;

                default:
                    System.out.println("Lua chon khong hop le!");
            }

        } catch (Exception e) {
            System.out.println("Vui long nhap mot so nguyen!");
        }

        sc.close();
        System.out.println("Ket thuc chuong trinh.");
    }

    public static void hienThiBoDoi(BoDoi boDoi) {

        System.out.println("========================================");

        boDoi.hienThiThongTin();

        System.out.println("--- Hoat dong chinh ---");

        boDoi.thucHienNhiemVu();
        boDoi.huanLuyen();
        boDoi.baoCao();
    }
}
