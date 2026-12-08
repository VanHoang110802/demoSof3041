import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SinhVienServiceTest {
    private SinhVienService service;
    @BeforeEach
    void setUp(){
        service = new SinhVienService();
        service.themSV( new SinhVien("SV001", "Van Hoang",18, 7.5f, 1, "CNTT"));
    }
    //tuong duong
    @Test
    public void HL_suaSV_tuongDuong(){
        SinhVien svMoi = new SinhVien("SV001", "Van Hoang",19, 7.5f, 1, "QTKD");
    }
    //bien diem HL: 0,1,9,10
    @Test
    public void HL_suaSV_bien0(){
        SinhVien svMoi = new SinhVien("SV001", "Van Hoang",19, 0, 1, "QTKD");
    }
    @Test
    public void HL_suaSV_bien1(){
        SinhVien svMoi = new SinhVien("SV001", "Van Hoang",19, 1, 1, "QTKD");
    }
    @Test
    public void HL_suaSV_bien9(){
        SinhVien svMoi = new SinhVien("SV001", "Van Hoang",19, 9, 1, "QTKD");
    }
    @Test
    public void HL_suaSV_bien10(){
        SinhVien svMoi = new SinhVien("SV001", "Van Hoang",19, 10, 1, "QTKD");
    }
    @Test
    public void HL_suaSV_bien5(){
        SinhVien svMoi = new SinhVien("SV001", "Van Hoang",19, 6, 1, "QTKD");
    }
    //validate cac truogn k de trong
    @Test
    public void KHL_maTrong(){
        SinhVien svMoi = new SinhVien("", "Van Hoang",19, 9, 1, "QTKD");
        assertThrows(IllegalArgumentException.class, ()->{service.suaSV(svMoi);});
    }
    @Test
    public void KHL_tenTrong(){
        SinhVien svMoi = new SinhVien("SV001", "",19, 9, 1, "QTKD");
        assertThrows(IllegalArgumentException.class, ()->{service.suaSV(svMoi);});
    }
    @Test
    public void KHL_chuyenNganhTrong(){
        SinhVien svMoi = new SinhVien("SV001", "Van Hoang",19, 9, 1, "");
        assertThrows(IllegalArgumentException.class, ()->{service.suaSV(svMoi);});
    }

}