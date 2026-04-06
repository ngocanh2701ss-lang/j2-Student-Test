package repository;

//Chứa các phương thức thao tác với CSDL
//Nhớ import java.sql.*;
import java.sql.*;
import java.util.ArrayList;
import model.SinhVien;
import util.DbConnection;

public class SinhVienRepo {

    String sql;
    Connection cn;
    PreparedStatement ps;
    ResultSet rs;

    //Hàm tạo => nhớ gọi kết nối
    public SinhVienRepo() {
        cn = DbConnection.getConnection();
    }

    //vào CSDL => lấy toàn bộ SV => trả về list
    public ArrayList<SinhVien> getAll() {
        ArrayList<SinhVien> lst = new ArrayList<>();
        try {
            sql = "select Masv, Hoten, GioiTinh, DiemTB\n"
                    + "from SINHVIEN";
            //tạo Statement
            ps = cn.prepareStatement(sql);
            //thi hành sql => dùng resulset nhận kq
            rs = ps.executeQuery();
            //Duyệt rs=> lấy dữ liệu đổ vào list
            while (rs.next()) {
                String maSV = rs.getString(1);//lấy theo thứ tự cột
                String hoTen = rs.getString(2);
                boolean gioiTinh = rs.getBoolean(3);
                double diemTB = rs.getDouble(4);
                //Thêm vào list
                lst.add(new SinhVien(maSV, hoTen, gioiTinh, diemTB));
            }
        } catch (Exception e) {
            e.printStackTrace();//in dòng gây lỗi
        }
        return lst;
    }

    //Vào CSDL tìm theo masv.
    //Nếu tìm thấy thì trả về SinhVien. Không tim thầy trả về null
    public SinhVien findByMaSV(String maSVTim) {
        try {
            sql = "select Masv, Hoten, GioiTinh, DiemTB\n"
                    + "from SINHVIEN\n"
                    + "where Masv =?";
            //tạo Statement
            ps = cn.prepareStatement(sql);
            //Gán giá tri cho dấu ?
            ps.setObject(1, maSVTim);
            //thi hành sql => dùng resulset nhận kq
            rs = ps.executeQuery();
            //Duyệt rs=> lấy dữ liệu đổ vào list
            while (rs.next()) {
                String maSV = rs.getString(1);//lấy theo thứ tự cột
                String hoTen = rs.getString(2);
                boolean gioiTinh = rs.getBoolean(3);
                double diemTB = rs.getDouble(4);
                //trả về SV
                return new SinhVien(maSV, hoTen, gioiTinh, diemTB);
            }
        } catch (Exception e) {
            e.printStackTrace();//in dòng gây lỗi
        }
        return null;
    }

    //Thêm SV vào CSDL => trả về số nguyên là số dòng thêm được
    public int addSinhVien(SinhVien sv) {
        int row = 0;
        try {
            //Nhớ để ý xem khóa chính có tự động tăng không nhé.
            sql = "insert SINHVIEN(Masv, Hoten, GioiTinh, DiemTB)\n"
                    + "values(?,?,?,?)";
            //Tạo Statemnet
            ps = cn.prepareStatement(sql);
            //Gán giá trị cho các dấu ?
            ps.setObject(1, sv.getMaSV());
            ps.setObject(2, sv.getHoTen());
            ps.setObject(3, sv.isGioiTinh());
            ps.setObject(4, sv.getDiemTB());
            //thi hành câu sql
            row = ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return row;
    }

    //sửa SV vào CSDL => trả về số nguyên là số dòng sửa được
    public int updateSinhVien(SinhVien sv) {
        int row = 0;
        try {
            sql = "update SINHVIEN\n"
                    + "set Hoten=?, GioiTinh =?, DiemTB=?\n"
                    + "where Masv =?";
            //Tạo Statemnet
            ps = cn.prepareStatement(sql);
            //Gán giá trị cho các dấu ?
            ps.setObject(4, sv.getMaSV());
            ps.setObject(1, sv.getHoTen());
            ps.setObject(2, sv.isGioiTinh());
            ps.setObject(3, sv.getDiemTB());
            //thi hành câu sql
            row = ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return row;
    }

    //xóa trong CSDL => trả về số nguyên là số dòng xóa được
    public int deleteSinhVien(String maSVXoa) {
        int row = 0;
        try {
            sql = "delete from SINHVIEN\n"
                    + "where Masv=?";
            //Tạo Statemnet
            ps = cn.prepareStatement(sql);
            //Gán giá trị cho các dấu ?
            ps.setObject(1, maSVXoa);            
            //thi hành câu sql
            row = ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return row;
    }
    

}
