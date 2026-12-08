import java.util.ArrayList;
import java.util.List;

public class SinhVienService {
    private List<SinhVien> dsSinhVien = new ArrayList<>();

    //them
    public void themSV(SinhVien sv){
        dsSinhVien.add(sv);
    }
    //sua
    public boolean suaSV(SinhVien svMoi){
        if (svMoi == null){
            throw new IllegalArgumentException("Doi tuong dinh vien k duoc de trong");
        }
        //validate trong
        if (svMoi.getMaSV() == null || svMoi.getMaSV().trim().isEmpty() ||
                svMoi.getTen() == null || svMoi.getTen().trim().isEmpty() ||
                svMoi.getChuyenNganh() == null || svMoi.getChuyenNganh().trim().isEmpty()){
            throw new IllegalArgumentException("Cac truong k duoc de trong");
        }
        //validate diem: 0 den 10
        if (svMoi.getDiemTrungBinh() < 0.0f || svMoi.getDiemTrungBinh() > 10.0f){
            throw new IllegalArgumentException("Diem phai nam trong khoang tu 0 den 10");
        }
        for (SinhVien sv : dsSinhVien){
            if (sv.getMaSV().equals(svMoi.getMaSV())){
                sv.setTen(svMoi.getTen());
                sv.setTuoi(sv.getTuoi());
                sv.setDiemTrungBinh(svMoi.getDiemTrungBinh());
                sv.setKyHoc(svMoi.getKyHoc());
                sv.setChuyenNganh(svMoi.getChuyenNganh());
                return true;
            }
        }
        throw new IllegalArgumentException("Khong tin thay ma sinh vien: "+svMoi.getMaSV());
    }

}
