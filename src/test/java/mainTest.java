import org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class mainTest {
    // Ky thuat phan vung tuong duong:
// Phan vung hop le: 1 <= a <= b <= 1000
// Phan vung khong hop le:
// a < 1
// b > 1000
// a > b

    // Ky thuat gia tri bien:
// Bien duoi: 0, 1, 2
// Bien tren: 999, 1000, 1001

    private main tinhTongCacSo;
    @BeforeEach
    public void setup() {
        tinhTongCacSo = new main();
    }

    @Test
    public void HopLe_Bien_1() {
        int testThucTe = tinhTongCacSo.tinhTongCacSoNguyen(1, 2);
        int testMongMuon = 3;
        assertEquals(testMongMuon, testThucTe);
    }
    @Test
    public void HopLe_Bien_2() {
        int testThucTe = tinhTongCacSo.tinhTongCacSoNguyen(2, 3);
        int testMongMuon = 5;
        assertEquals(testMongMuon, testThucTe);
    }
    @Test
    public void HopLe_Bien_999() {
        int testThucTe = tinhTongCacSo.tinhTongCacSoNguyen(999, 1000);
        int testMongMuon = 1999;
        assertEquals(testMongMuon, testThucTe);
    }
    @Test
    public void HopLe_Bien_1000() {
        int testThucTe = tinhTongCacSo.tinhTongCacSoNguyen(1000, 1000);
        int testMongMuon = 1000;
        assertEquals(testMongMuon, testThucTe);
    }
    @Test
    public void Khong_HopLe_Bien_0() {
        assertThrows(IllegalArgumentException.class, () -> {tinhTongCacSo.tinhTongCacSoNguyen(0, 2);});
    }
    @Test
    public void Khong_HopLe_Bien_1001() {
        assertThrows(IllegalArgumentException.class, () -> {tinhTongCacSo.tinhTongCacSoNguyen(1001, 1002);});
    }
    @Test
    public void PhanVung_HopLe() {
        int testThucTe = tinhTongCacSo.tinhTongCacSoNguyen(100, 500);
        int testMongMuon = 120300;
        assertEquals(testMongMuon, testThucTe);
    }
    @Test
    public void PhanVung_Khong_HopLe() {
        assertThrows(IllegalArgumentException.class, () -> {tinhTongCacSo.tinhTongCacSoNguyen(0, 2);});
    }
}