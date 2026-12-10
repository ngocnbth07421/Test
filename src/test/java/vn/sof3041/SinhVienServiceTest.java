package vn.sof3041;

import java.util.NoSuchElementException;
import java.util.stream.Stream;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class SinhVienServiceTest {
    private static final String MA = "SV001";
    private final SinhVienService service = new SinhVienService();
    private final SinhVien banDau = new SinhVien(MA, "An", 19, 7, 2, "CNTT");

    @BeforeEach
    void chuanBi() {
        service.them(banDau);
    }

    @ParameterizedTest
    @ValueSource(floats = {0, 0.01f, 5, 9.99f, 10})
    void suaSinhVienVoiDiemHopLe(float diem) {
        SinhVien banSua = new SinhVien(MA, "Bình", 20, diem, 3, "KTPM");
        service.sua(banSua);
        assertEquals(banSua, service.timTheoMa(MA).orElseThrow());
    }

    @ParameterizedTest
    @ValueSource(floats = {-5, -0.01f, 10.01f, 15, Float.NaN,
                          Float.NEGATIVE_INFINITY, Float.POSITIVE_INFINITY})
    void tuChoiDiemKhongHopLe(float diem) {
        tuChoiVaGiuDuLieu(new SinhVien(MA, "Bình", 20, diem, 3, "KTPM"));
    }

    @ParameterizedTest
    @MethodSource("thieuTruongBatBuoc")
    void tuChoiKhiThieuTruongBatBuoc(SinhVien banSua) {
        tuChoiVaGiuDuLieu(banSua);
    }

    static Stream<SinhVien> thieuTruongBatBuoc() {
        return Stream.of(null, "", "  ").flatMap(trong -> Stream.of(
                new SinhVien(trong, "Bình", 20, 8, 3, "KTPM"),
                new SinhVien(MA, trong, 20, 8, 3, "KTPM"),
                new SinhVien(MA, "Bình", 20, 8, 3, trong)));
    }

    @Test
    void tuChoiTuoiBangKhong() {
        tuChoiVaGiuDuLieu(new SinhVien(MA, "Bình", 0, 8, 3, "KTPM"));
    }

    @Test
    void tuChoiKyHocBangKhong() {
        tuChoiVaGiuDuLieu(new SinhVien(MA, "Bình", 20, 8, 0, "KTPM"));
    }

    @Test
    void tuChoiSinhVienNull() {
        tuChoiVaGiuDuLieu(null);
    }

    @Test
    void tuChoiMaKhongTonTai() {
        SinhVien banSua = new SinhVien("SV999", "Bình", 20, 8, 3, "KTPM");
        assertThrows(NoSuchElementException.class, () -> service.sua(banSua));
        assertTrue(service.timTheoMa("SV999").isEmpty());
        assertEquals(banDau, service.timTheoMa(MA).orElseThrow());
    }

    private void tuChoiVaGiuDuLieu(SinhVien banSua) {
        assertThrows(IllegalArgumentException.class, () -> service.sua(banSua));
        assertEquals(banDau, service.timTheoMa(MA).orElseThrow());
    }
}
