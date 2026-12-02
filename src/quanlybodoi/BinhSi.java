package quanlybodoi;

import java.time.LocalDate;

public class BinhSi extends BoDoi {
    private String loaiQuanNhan;
    private int thoiHanPhucVu;

    public BinhSi(String ma, String ten, LocalDate ngaySinh, String gioiTinh, String queQuan, String sdt,
            LocalDate ngayNhapNgu, String loaiQuanNhan, int thoiHan) {
        super(ma, ten, ngaySinh, gioiTinh, queQuan, sdt, ngayNhapNgu);
        this.loaiQuanNhan = loaiQuanNhan;
        this.thoiHanPhucVu = thoiHan;
    }

    public String getLoaiQuanNhan() {
        return loaiQuanNhan;
    }

    public void setLoaiQuanNhan(String loaiQuanNhan) {
        this.loaiQuanNhan = loaiQuanNhan;
    }

    public int getThoiHanPhucVu() {
        return thoiHanPhucVu;
    }

    public void setThoiHanPhucVu(int thoiHanPhucVu) {
        this.thoiHanPhucVu = thoiHanPhucVu;
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("Loai quan nhan: " + loaiQuanNhan);
        System.out.println("Thoi han phuc vu (thang): " + thoiHanPhucVu);
    }

    @Override
    public void thucHienNhiemVu() {
        System.out.println("Binh si " + getHoTen() + " dang truc tiep thuc hien nhiem vu duoc giao.");
    }

    @Override
    public void huanLuyen() {
        System.out.println("Binh si " + getHoTen() + " dang tham gia ren luyen the luc va ky thuat chien dau.");
    }

    @Override
    public void baoCao() {
        System.out.println("Binh si " + getHoTen() + " bao cao ket qua thuc hien nhiem vu voi cap tren.");
    }
}
