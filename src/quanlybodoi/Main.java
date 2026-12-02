package quanlybodoi;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<BoDoi> danhSachBoDoi = new ArrayList<>();

        danhSachBoDoi.add(new SiQuan(
                "SQ001", "Nguyen Van An", LocalDate.of(1992, 5, 15),
                "Nam", "Ha Noi", "0912345678", LocalDate.of(2012, 9, 1),
                "Dai hoc", "Chi huy tham muu", 2020));

        danhSachBoDoi.add(new HaSiQuan(
                "HSQ001", "Tran Minh Quan", LocalDate.of(2001, 8, 20),
                "Nam", "Nam Dinh", "0987654321", LocalDate.of(2023, 2, 15),
                "Tieu doi truong bo binh", 3));

        danhSachBoDoi.add(new BinhSi(
                "BS001", "Do Xuan Tung", LocalDate.of(2005, 11, 2),
                "Nam", "Hung Yen", "0901234567", LocalDate.of(2026, 2, 25),
                "Nghia vu quan su", 24));

        for (BoDoi boDoi : danhSachBoDoi) {
            System.out.println("========================================");
            boDoi.hienThiThongTin();
            System.out.println("--- Hoat dong chinh (IAction) ---");
            boDoi.thucHienNhiemVu();
            boDoi.huanLuyen();
            boDoi.baoCao();
        }
    }
}
