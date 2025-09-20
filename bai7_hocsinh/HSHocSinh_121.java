package bai7_hocsinh;

import javax.swing.*;

public class HSHocSinh_121 extends Nguoi_121 {
    String lop_121;
    String khoaHoc_121;
    String kyHoc_121;

    public void nhapHSHS() {
        super.nhapThongTin();
        lop_121 = JOptionPane.showInputDialog("Nhap lop: ");
        khoaHoc_121 = JOptionPane.showInputDialog("Nhap khoa hoc: ");
        kyHoc_121 = JOptionPane.showInputDialog("Nhap ky hoc: ");
    }

    @Override
    public String hienThiThongTin() {
        return super.hienThiThongTin() +
                ", Lop: " + lop_121 +
                ", Khoa hoc: " + khoaHoc_121 +
                ", Ky hoc: " + kyHoc_121;
    }
}
