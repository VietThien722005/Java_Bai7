package bai7_hocsinh;

import javax.swing.*;
import java.util.ArrayList;

public class bai7_hocsinh {
    public static void main(String[] args) {
        ArrayList<HSHocSinh_121> dsHS_121 = new ArrayList<>();

        while (true) {
            String menu = "===== MENU =====\n" +
                    "1. Nhap danh sach hoc sinh\n" +
                    "2. Hien thi danh sach hoc sinh\n" +
                    "3. Hien thi hoc sinh sinh nam 1985 va que Thai Nguyen\n" +
                    "4. Hien thi hoc sinh lop 10A1\n" +
                    "5. Thoat\n" +
                    "Nhap lua chon: ";

            int chon;
            try {
                chon = Integer.parseInt(JOptionPane.showInputDialog(menu));
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Vui long nhap so hop le!");
                continue;
            }

            switch (chon) {
                case 1: {
                    int n = Integer.parseInt(JOptionPane.showInputDialog("Nhap so luong hoc sinh: "));
                    for (int i = 0; i < n; i++) {
                        JOptionPane.showMessageDialog(null, "Nhap thong tin hoc sinh thu " + (i + 1));
                        HSHocSinh_121 hs = new HSHocSinh_121();
                        hs.nhapHSHS();
                        dsHS_121.add(hs);
                    }
                    break;
                }
                case 2: {
                    StringBuilder sb = new StringBuilder("=== DANH SACH HOC SINH ===\n");
                    for (HSHocSinh_121 hs : dsHS_121) {
                        sb.append(hs.hienThiThongTin()).append("\n");
                    }
                    JOptionPane.showMessageDialog(null, sb.toString());
                    break;
                }
                case 3: {
                    StringBuilder sb = new StringBuilder("=== HOC SINH SINH NAM 1985 VA QUE THAI NGUYEN ===\n");
                    for (HSHocSinh_121 hs : dsHS_121) {
                        if (hs.ngaySinh_121.endsWith("1985") && hs.queQuan_121.equalsIgnoreCase("Thai Nguyen")) {
                            sb.append(hs.hienThiThongTin()).append("\n");
                        }
                    }
                    JOptionPane.showMessageDialog(null, sb.toString());
                    break;
                }
                case 4: {
                    StringBuilder sb = new StringBuilder("=== HOC SINH LOP 10A1 ===\n");
                    for (HSHocSinh_121 hs : dsHS_121) {
                        if (hs.lop_121.equalsIgnoreCase("10A1")) {
                            sb.append(hs.hienThiThongTin()).append("\n");
                        }
                    }
                    JOptionPane.showMessageDialog(null, sb.toString());
                    break;
                }
                case 5: {
                    JOptionPane.showMessageDialog(null, "Tam biet!");
                    System.exit(0);
                }
                default:
                    JOptionPane.showMessageDialog(null, "Lua chon khong hop le!");
            }
        }
    }
}
