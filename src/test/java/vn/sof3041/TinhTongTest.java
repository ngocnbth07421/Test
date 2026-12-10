package vn.sof3041;

import java.util.stream.IntStream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class TinhTongTest {
    @ParameterizedTest(name = "Giá trị {0}, tổng kỳ vọng {1}")
    @CsvSource({"-50,0", "0,0", "1,1", "2,2", "500,500",
                "999,999", "1000,1000", "1001,0", "1500,0"})
    void bienVaPhanVung(int giaTri, long kyVong) {
        assertEquals(kyVong, TinhTong.tongTrongKhoang(new int[]{giaTri}));
    }

    @Test
    void mangHonHopVaCoSoLap() {
        assertEquals(1011, TinhTong.tongTrongKhoang(new int[]{-1, 0, 1, 5, 5, 1000, 1001}));
    }

    @Test
    void mangChuaDayDuTuMotDenMotNghin() {
        assertEquals(500_500, TinhTong.tongTrongKhoang(IntStream.rangeClosed(1, 1000).toArray()));
    }

    @Test
    void mangRong() {
        assertEquals(0, TinhTong.tongTrongKhoang(new int[0]));
    }

    @Test
    void mangNull() {
        assertThrows(IllegalArgumentException.class, () -> TinhTong.tongTrongKhoang(null));
    }
}
