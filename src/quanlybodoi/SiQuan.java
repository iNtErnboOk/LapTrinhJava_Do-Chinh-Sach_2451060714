package quanlybodoi;

import java.time.LocalDate;

public class SiQuan extends BoDoi {
    private String trinhDoChuyenMon;
    private String chuyenNganh;
    private int namPhongHam;

    public SiQuan(String ma, String ten, LocalDate ngaySinh, String gioiTinh, String queQuan, String sdt,
            LocalDate ngayNhapNgu, String trinhDo, String chuyenNganh, int namPhongHam) {
        super(ma, ten, ngaySinh, gioiTinh, queQuan, sdt, ngayNhapNgu);
        this.trinhDoChuyenMon = trinhDo;
        this.chuyenNganh = chuyenNganh;
        this.namPhongHam = namPhongHam;
    }

    public String getTrinhDoChuyenMon() {
        return trinhDoChuyenMon;
    }

    public void setTrinhDoChuyenMon(String trinhDoChuyenMon) {
        this.trinhDoChuyenMon = trinhDoChuyenMon;
    }

    public String getChuyenNganh() {
        return chuyenNganh;
    }

    public void setChuyenNganh(String chuyenNganh) {
        this.chuyenNganh = chuyenNganh;
    }

    public int getNamPhongHam() {
        return namPhongHam;
    }

    public void setNamPhongHam(int namPhongHam) {
        this.namPhongHam = namPhongHam;
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("Trinh do chuyen mon: " + trinhDoChuyenMon);
        System.out.println("Chuyen nganh: " + chuyenNganh);
        System.out.println("Nam phong ham: " + namPhongHam);
    }

    @Override
    public void thucHienNhiemVu() {
        System.out.println("Si quan " + getHoTen() + " dang chi huy, lap ke hoach va phan cong nhiem vu.");
    }

    @Override
    public void huanLuyen() {
        System.out.println("Si quan " + getHoTen() + " dang to chuc va dieu hanh cong tac huan luyen.");
    }

    @Override
    public void baoCao() {
        System.out.println("Si quan " + getHoTen() + " bao cao tinh hinh don vi len cap chi huy cao hon.");
    }
}
