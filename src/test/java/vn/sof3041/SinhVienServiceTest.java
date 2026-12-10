package vn.sof3041;

import java.util.NoSuchElementException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SinhVienServiceTest {
    private static final String MA = "SV001";

    private SinhVienService service;
    private SinhVien banDau;

    @BeforeEach
    public void setUp() {
        service = new SinhVienService();
        banDau = new SinhVien(MA, "An", 19, 7, 2, "CNTT");
        service.them(banDau);
    }

    // Biên điểm hợp lệ.
    @Test
    public void HL_bien0() {
        SinhVien mongMuon = new SinhVien(MA, "Bình", 20, 0, 3, "KTPM");
        service.sua(mongMuon);
        SinhVien thucTe = service.timTheoMa(MA).orElseThrow();
        assertSinhVien(mongMuon, thucTe);
    }

    @Test
    public void HL_bien0_01() {
        SinhVien mongMuon = new SinhVien(MA, "Bình", 20, 0.01f, 3, "KTPM");
        service.sua(mongMuon);
        SinhVien thucTe = service.timTheoMa(MA).orElseThrow();
        assertSinhVien(mongMuon, thucTe);
    }

    @Test
    public void HL_bien9_99() {
        SinhVien mongMuon = new SinhVien(MA, "Bình", 20, 9.99f, 3, "KTPM");
        service.sua(mongMuon);
        SinhVien thucTe = service.timTheoMa(MA).orElseThrow();
        assertSinhVien(mongMuon, thucTe);
    }

    @Test
    public void HL_bien10() {
        SinhVien mongMuon = new SinhVien(MA, "Bình", 20, 10, 3, "KTPM");
        service.sua(mongMuon);
        SinhVien thucTe = service.timTheoMa(MA).orElseThrow();
        assertSinhVien(mongMuon, thucTe);
    }

    // Biên điểm không hợp lệ.
    @Test
    public void KHL_bienDuoi0() {
        SinhVien banSua = new SinhVien(MA, "Bình", 20, -0.01f, 3, "KTPM");
        assertThrows(IllegalArgumentException.class, () -> service.sua(banSua));
        assertSame(banDau, service.timTheoMa(MA).orElseThrow());
    }

    @Test
    public void KHL_bienTren10() {
        SinhVien banSua = new SinhVien(MA, "Bình", 20, 10.01f, 3, "KTPM");
        assertThrows(IllegalArgumentException.class, () -> service.sua(banSua));
        assertSame(banDau, service.timTheoMa(MA).orElseThrow());
    }

    // Phân vùng tương đương và điểm không hữu hạn.
    @Test
    public void HL_tuongDuong5() {
        SinhVien mongMuon = new SinhVien(MA, "Bình", 20, 5, 3, "KTPM");
        service.sua(mongMuon);
        SinhVien thucTe = service.timTheoMa(MA).orElseThrow();
        assertSinhVien(mongMuon, thucTe);
    }

    @Test
    public void KHL_diemAm() {
        SinhVien banSua = new SinhVien(MA, "Bình", 20, -5, 3, "KTPM");
        assertThrows(IllegalArgumentException.class, () -> service.sua(banSua));
        assertSame(banDau, service.timTheoMa(MA).orElseThrow());
    }

    @Test
    public void KHL_diem15() {
        SinhVien banSua = new SinhVien(MA, "Bình", 20, 15, 3, "KTPM");
        assertThrows(IllegalArgumentException.class, () -> service.sua(banSua));
        assertSame(banDau, service.timTheoMa(MA).orElseThrow());
    }

    @Test
    public void KHL_diemNaN() {
        SinhVien banSua = new SinhVien(MA, "Bình", 20, Float.NaN, 3, "KTPM");
        assertThrows(IllegalArgumentException.class, () -> service.sua(banSua));
        assertSame(banDau, service.timTheoMa(MA).orElseThrow());
    }

    @Test
    public void KHL_diemAmVoCuc() {
        SinhVien banSua = new SinhVien(MA, "Bình", 20, Float.NEGATIVE_INFINITY, 3, "KTPM");
        assertThrows(IllegalArgumentException.class, () -> service.sua(banSua));
        assertSame(banDau, service.timTheoMa(MA).orElseThrow());
    }

    @Test
    public void KHL_diemDuongVoCuc() {
        SinhVien banSua = new SinhVien(MA, "Bình", 20, Float.POSITIVE_INFINITY, 3, "KTPM");
        assertThrows(IllegalArgumentException.class, () -> service.sua(banSua));
        assertSame(banDau, service.timTheoMa(MA).orElseThrow());
    }

    // Validate các trường bắt buộc.
    @Test
    public void KHL_maSVNull() {
        SinhVien banSua = new SinhVien(null, "Bình", 20, 8, 3, "KTPM");
        assertThrows(IllegalArgumentException.class, () -> service.sua(banSua));
        assertSame(banDau, service.timTheoMa(MA).orElseThrow());
    }

    @Test
    public void KHL_maSVRong() {
        SinhVien banSua = new SinhVien("", "Bình", 20, 8, 3, "KTPM");
        assertThrows(IllegalArgumentException.class, () -> service.sua(banSua));
        assertSame(banDau, service.timTheoMa(MA).orElseThrow());
    }

    @Test
    public void KHL_maSVKhoangTrang() {
        SinhVien banSua = new SinhVien("  ", "Bình", 20, 8, 3, "KTPM");
        assertThrows(IllegalArgumentException.class, () -> service.sua(banSua));
        assertSame(banDau, service.timTheoMa(MA).orElseThrow());
    }

    @Test
    public void KHL_tenNull() {
        SinhVien banSua = new SinhVien(MA, null, 20, 8, 3, "KTPM");
        assertThrows(IllegalArgumentException.class, () -> service.sua(banSua));
        assertSame(banDau, service.timTheoMa(MA).orElseThrow());
    }

    @Test
    public void KHL_tenRong() {
        SinhVien banSua = new SinhVien(MA, "", 20, 8, 3, "KTPM");
        assertThrows(IllegalArgumentException.class, () -> service.sua(banSua));
        assertSame(banDau, service.timTheoMa(MA).orElseThrow());
    }

    @Test
    public void KHL_tenKhoangTrang() {
        SinhVien banSua = new SinhVien(MA, "  ", 20, 8, 3, "KTPM");
        assertThrows(IllegalArgumentException.class, () -> service.sua(banSua));
        assertSame(banDau, service.timTheoMa(MA).orElseThrow());
    }

    @Test
    public void KHL_chuyenNganhNull() {
        SinhVien banSua = new SinhVien(MA, "Bình", 20, 8, 3, null);
        assertThrows(IllegalArgumentException.class, () -> service.sua(banSua));
        assertSame(banDau, service.timTheoMa(MA).orElseThrow());
    }

    @Test
    public void KHL_chuyenNganhRong() {
        SinhVien banSua = new SinhVien(MA, "Bình", 20, 8, 3, "");
        assertThrows(IllegalArgumentException.class, () -> service.sua(banSua));
        assertSame(banDau, service.timTheoMa(MA).orElseThrow());
    }

    @Test
    public void KHL_chuyenNganhKhoangTrang() {
        SinhVien banSua = new SinhVien(MA, "Bình", 20, 8, 3, "  ");
        assertThrows(IllegalArgumentException.class, () -> service.sua(banSua));
        assertSame(banDau, service.timTheoMa(MA).orElseThrow());
    }

    @Test
    public void KHL_tuoiBang0() {
        SinhVien banSua = new SinhVien(MA, "Bình", 0, 8, 3, "KTPM");
        assertThrows(IllegalArgumentException.class, () -> service.sua(banSua));
        assertSame(banDau, service.timTheoMa(MA).orElseThrow());
    }

    @Test
    public void KHL_kyHocBang0() {
        SinhVien banSua = new SinhVien(MA, "Bình", 20, 8, 0, "KTPM");
        assertThrows(IllegalArgumentException.class, () -> service.sua(banSua));
        assertSame(banDau, service.timTheoMa(MA).orElseThrow());
    }

    @Test
    public void KHL_sinhVienNull() {
        SinhVien banSua = null;
        assertThrows(IllegalArgumentException.class, () -> service.sua(banSua));
        assertSame(banDau, service.timTheoMa(MA).orElseThrow());
    }

    @Test
    public void KHL_maKhongTonTai() {
        SinhVien banSua = new SinhVien("SV999", "Bình", 20, 8, 3, "KTPM");
        assertThrows(NoSuchElementException.class, () -> service.sua(banSua));
        assertSame(banDau, service.timTheoMa(MA).orElseThrow());
        assertTrue(service.timTheoMa("SV999").isEmpty());
    }

    private void assertSinhVien(SinhVien mongMuon, SinhVien thucTe) {
        assertEquals(mongMuon.getMaSV(), thucTe.getMaSV());
        assertEquals(mongMuon.getTen(), thucTe.getTen());
        assertEquals(mongMuon.getTuoi(), thucTe.getTuoi());
        assertEquals(mongMuon.getDiemTrungBinh(), thucTe.getDiemTrungBinh());
        assertEquals(mongMuon.getKyHoc(), thucTe.getKyHoc());
        assertEquals(mongMuon.getChuyenNganh(), thucTe.getChuyenNganh());
    }
}
