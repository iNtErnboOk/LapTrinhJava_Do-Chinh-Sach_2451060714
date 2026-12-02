package quanlybodoi;

import java.time.LocalDate;

public class HaSiQuan extends BoDoi {
    private String chuyenMonQuanSu;
    private int thoiGianPhucVu;

    public HaSiQuan(String ma, String ten, LocalDate ngaySinh, String gioiTinh, String queQuan, String sdt,
            LocalDate ngayNhapNgu, String chuyenMon, int thoiGian) {
        super(ma, ten, ngaySinh, gioiTinh, queQuan, sdt, ngayNhapNgu);
        this.chuyenMonQuanSu = chuyenMon;
        this.thoiGianPhucVu = thoiGian;
    }

    public String getChuyenMonQuanSu() {
        return chuyenMonQuanSu;
    }

    public void setChuyenMonQuanSu(String chuyenMonQuanSu) {
        this.chuyenMonQuanSu = chuyenMonQuanSu;
    }

    public int getThoiGianPhucVu() {
        return thoiGianPhucVu;
    }

    public void setThoiGianPhucVu(int thoiGianPhucVu) {
        this.thoiGianPhucVu = thoiGianPhucVu;
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("Chuyen mon quan su: " + chuyenMonQuanSu);
        System.out.println("Thoi gian phuc vu (nam): " + thoiGianPhucVu);
    }

    @Override
    public void thucHienNhiemVu() {
        System.out.println("Ha si quan " + getHoTen() + " dang ho tro chi huy va quan ly tieu doi.");
    }

    @Override
    public void huanLuyen() {
        System.out.println("Ha si quan " + getHoTen() + " dang huong dan ky chien thuat cho binh si.");
    }

    @Override
    public void baoCao() {
        System.out.println("Ha si quan " + getHoTen() + " bao cao quan so va tinh hinh tieu doi cho si quan chi huy.");
    }
}
