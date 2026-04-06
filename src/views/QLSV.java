package views;

import java.util.ArrayList;
import java.util.Scanner;
import model.SinhVien;
import repository.SinhVienRepo;

public class QLSV {

    //repo, sc: Nhớ khai báo static nhé. Static chỉ dùng với Static
    static SinhVienRepo repo = new SinhVienRepo();
    static Scanner sc = new Scanner(System.in);

    //Phương thức này nhớ khai báo static nhé.
    public static void xoaSV() {
        System.out.print("Mời nhập masv cần xóa:");
        String maSV = sc.nextLine();

        //gọi Repo để vào CSDL
        int row = repo.deleteSinhVien(maSV);
        //Xử lý kq
        if (row > 0) {
            System.out.println("xóa thành công sv:" + maSV);
            inDanhSachSV(); //gọi in lại DSSV
        } else {
            System.out.println("Không xóa được dòng nào");
        }
    }

    public static void xoaSV_Pro() {
        System.out.print("Mời nhập masv cần xóa:");
        String maSV = sc.nextLine();

        SinhVien svTim = repo.findByMaSV(maSV);
        if (svTim != null) {
            System.out.println("Đã tìm thấy SV cần xóa:" + svTim);
            //gọi Repo để vào CSDL
            int row = repo.deleteSinhVien(maSV);
            //Xử lý kq
            if (row > 0) {
                System.out.println("xóa thành công sv:" + svTim);
                inDanhSachSV(); //gọi in lại DSSV
            } else {
                System.out.println("Không xóa được dòng nào");
            }
        } else {
            System.out.println("Không tìm thấy SV có mã:" + maSV);
        }
    }

    public static void suaSV() {
        System.out.println("Mời nhập thông tin SV cần sửa:");
        System.out.print("Mời nhập masv:");
        String maSV = sc.nextLine();
        System.out.print("Mời nhập họ tên:");
        String hoTen = sc.nextLine();

        System.out.print("Mời nhập giới tính(Nam/nữ):");
        String gt = sc.nextLine();
        boolean gioiTinh = gt.equalsIgnoreCase("Nam") ? true : false;

        System.out.print("Mời nhập điểm TB:");
        double diemTB = Double.parseDouble(sc.nextLine());

        //Tạo SV với thông tin vừa nhập
        SinhVien sv = new SinhVien(maSV, hoTen, gioiTinh, diemTB);
        //gọi Repo để vào CSDL
        int row = repo.updateSinhVien(sv);
        //Xử lý kq
        if (row > 0) {
            System.out.println("sửa thành công sv:" + sv);
            inDanhSachSV(); //gọi in lại DSSV
        } else {
            System.out.println("Không sửa được dòng nào");
        }
    }

    public static void suaSV_Pro() {
        System.out.println("Mời nhập thông tin SV cần sửa:");
        System.out.print("Mời nhập masv:");
        String maSV = sc.nextLine();

        SinhVien svTim = repo.findByMaSV(maSV);
        if (svTim != null) {
            System.out.println("Đã tìm thấy SV cần sửa:" + svTim);
            System.out.println("Mời nhập thông Mới:");
            System.out.print("Mời nhập họ tên:");
            String hoTen = sc.nextLine();

            System.out.print("Mời nhập giới tính(Nam/nữ):");
            String gt = sc.nextLine();
            boolean gioiTinh = gt.equalsIgnoreCase("Nam") ? true : false;

            System.out.print("Mời nhập điểm TB:");
            double diemTB = Double.parseDouble(sc.nextLine());

            //Tạo SV với thông tin vừa nhập
            SinhVien sv = new SinhVien(maSV, hoTen, gioiTinh, diemTB);
            //gọi Repo để vào CSDL
            int row = repo.updateSinhVien(sv);
            //Xử lý kq
            if (row > 0) {
                System.out.println("sửa thành công sv:" + sv);
                inDanhSachSV(); //gọi in lại DSSV
            } else {
                System.out.println("Không sửa được dòng nào");
            }
        } else {
            System.out.println("Không tìm thấy SV có mã:" + maSV);
        }
    }

    public static void themSV() {
        System.out.println("Mời nhập thông tin SV cần thêm:");
        System.out.print("Mời nhập masv:");
        String maSV = sc.nextLine();
        System.out.print("Mời nhập họ tên:");
        String hoTen = sc.nextLine();

        System.out.print("Mời nhập giới tính(Nam/nữ):");
        String gt = sc.nextLine();
        boolean gioiTinh = gt.equalsIgnoreCase("Nam") ? true : false;

        System.out.print("Mời nhập điểm TB:");
        double diemTB = Double.parseDouble(sc.nextLine());

        //Tạo SV với thông tin vừa nhập
        SinhVien sv = new SinhVien(maSV, hoTen, gioiTinh, diemTB);
        //gọi Repo để vào CSDL
        int row = repo.addSinhVien(sv);
        //Xử lý kq
        if (row > 0) {
            System.out.println("Thêm thành công sv:" + sv);
            inDanhSachSV(); //gọi in lại DSSV
        } else {
            System.out.println("Không thêm được dòng nào");
        }
    }

    public static void timTheoMa() {
        System.out.print("Mời bạn nhập masv cần tìm:");
        String ma = sc.nextLine();
        //gọi phương thức tìm bên repo
        SinhVien sv = repo.findByMaSV(ma);
        //thông báo kq
        if (sv != null) {
            System.out.println("Đã tìm thấy sv:" + sv);
        } else {
            System.out.println("Không tìm thấy sv có mã:" + ma);
        }
    }

    public static void inDanhSachSV() {
        //gọi getAll của repo để lấy toàn bộ sinh
        ArrayList<SinhVien> list = repo.getAll();
        //Duyệt list => in toàn bộ sv
        System.out.println("DSSV là:");
        for (SinhVien sv : list) {
            System.out.println(sv);
        }
    }

    public static void main(String[] args) {
        int chon;
        while (true) {
            System.out.println("----------------------------------------");
            System.out.println("|1. Load toàn bộ dữ liệu               |");
            System.out.println("|2. Thêm SV                            |");
            System.out.println("|3. Sửa SV                             |");
            System.out.println("|4. Xóa SV                             |");
            System.out.println("|5. Tìm theo mã sv                     |");
            System.out.println("|6. Sửa SV Pro                         |");
            System.out.println("|7. Xóa SV Pro                         |");
            System.out.println("|0. Thoát                              |");
            System.out.println("----------------------------------------");
            System.out.print("Mời bạn chọn 1 mục:");
            chon = Integer.parseInt(sc.nextLine());
            switch (chon) {
                case 1:
                    System.out.println("|1. Load toàn bộ dữ liệu               |");
                    inDanhSachSV();
                    break;
                case 2:
                    System.out.println("|2. Thêm SV               |");
                    themSV();
                    break;
                case 3:
                    System.out.println("|3. Sửa SV                             |");
                    suaSV();
                    break;
                case 4:
                    System.out.println("|4. Xóa SV                             |");
                    xoaSV();
                    break;
                case 5:
                    System.out.println("|5. Tìm theo mã sv                     |");
                    timTheoMa();
                    break;
                case 6:
                    System.out.println("|6. Sửa SV Pro                         |");
                    suaSV_Pro();
                    break;
                case 7:
                    System.out.println("|7. Xóa SV Pro                         |");
                    xoaSV_Pro();
                    break;
                case 0:
                    System.out.println("|0. Thoát                              |");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Mục bạn chọn không có, vui lòng chọn lại");
                    break;
            }
        }
    }

}
