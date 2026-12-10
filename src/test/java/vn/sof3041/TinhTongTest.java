package vn.sof3041;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TinhTongTest {
    private TinhTong tinhTong;

    @BeforeEach
    public void setUp() {
        tinhTong = new TinhTong();
    }

    // Biên hợp lệ.
    @Test
    public void HL_bien1() {
        long thucTe = tinhTong.tinhTong(new int[]{1});
        long mongMuon = 1;
        assertEquals(mongMuon, thucTe);
    }

    @Test
    public void HL_bien2() {
        long thucTe = tinhTong.tinhTong(new int[]{2});
        long mongMuon = 2;
        assertEquals(mongMuon, thucTe);
    }

    @Test
    public void HL_bien999() {
        long thucTe = tinhTong.tinhTong(new int[]{999});
        long mongMuon = 999;
        assertEquals(mongMuon, thucTe);
    }

    @Test
    public void HL_bien1000() {
        long thucTe = tinhTong.tinhTong(new int[]{1000});
        long mongMuon = 1000;
        assertEquals(mongMuon, thucTe);
    }

    // Biên ngoài đoạn, phần tử không được cộng.
    @Test
    public void KHL_bien0() {
        long thucTe = tinhTong.tinhTong(new int[]{0});
        long mongMuon = 0;
        assertEquals(mongMuon, thucTe);
    }

    @Test
    public void KHL_bien1001() {
        long thucTe = tinhTong.tinhTong(new int[]{1001});
        long mongMuon = 0;
        assertEquals(mongMuon, thucTe);
    }

    // Phân vùng tương đương.
    @Test
    public void HL_tuongDuong500() {
        long thucTe = tinhTong.tinhTong(new int[]{500});
        long mongMuon = 500;
        assertEquals(mongMuon, thucTe);
    }

    @Test
    public void KHL_tuongDuongAm() {
        long thucTe = tinhTong.tinhTong(new int[]{-50});
        long mongMuon = 0;
        assertEquals(mongMuon, thucTe);
    }

    @Test
    public void KHL_tuongDuong1500() {
        long thucTe = tinhTong.tinhTong(new int[]{1500});
        long mongMuon = 0;
        assertEquals(mongMuon, thucTe);
    }

    // Các trường hợp của mảng.
    @Test
    public void HL_mangHonHopCoSoLap() {
        long thucTe = tinhTong.tinhTong(new int[]{-1, 0, 1, 5, 5, 1000, 1001});
        long mongMuon = 1011;
        assertEquals(mongMuon, thucTe);
    }

    @Test
    public void HL_mangTu1Den1000() {
        int[] mang = new int[1000];
        for (int i = 0; i < mang.length; i++) {
            mang[i] = i + 1;
        }

        long thucTe = tinhTong.tinhTong(mang);
        long mongMuon = 500_500;
        assertEquals(mongMuon, thucTe);
    }

    @Test
    public void HL_mangRong() {
        long thucTe = tinhTong.tinhTong(new int[0]);
        long mongMuon = 0;
        assertEquals(mongMuon, thucTe);
    }

    @Test
    public void KHL_mangNull() {
        assertThrows(IllegalArgumentException.class, () -> tinhTong.tinhTong(null));
    }
}
