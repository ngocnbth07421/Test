package vn.sof3041;

import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;

public final class SinhVienService {
    private final Map<String, SinhVien> danhSach = new HashMap<>();

    public void them(SinhVien sinhVien) {
        kiemTra(sinhVien);
        if (danhSach.putIfAbsent(sinhVien.getMaSV(), sinhVien) != null) {
            throw new IllegalArgumentException("Mã sinh viên đã tồn tại");
        }
    }

    public Optional<SinhVien> timTheoMa(String maSV) {
        return Optional.ofNullable(danhSach.get(maSV));
    }

    public void sua(SinhVien sinhVien) {
        kiemTra(sinhVien);
        if (danhSach.replace(sinhVien.getMaSV(), sinhVien) == null) {
            throw new NoSuchElementException("Không tìm thấy mã sinh viên");
        }
    }

    private static void kiemTra(SinhVien sinhVien) {
        if (sinhVien == null) {
            throw new IllegalArgumentException("Thiếu sinh viên");
        }
        batBuoc("Mã sinh viên", sinhVien.getMaSV());
        batBuoc("Tên", sinhVien.getTen());
        batBuoc("Chuyên ngành", sinhVien.getChuyenNganh());
        if (sinhVien.getTuoi() <= 0 || sinhVien.getKyHoc() <= 0) {
            throw new IllegalArgumentException("Tuổi và kỳ học phải lớn hơn 0");
        }
        float diem = sinhVien.getDiemTrungBinh();
        if (!Float.isFinite(diem) || diem < 0 || diem > 10) {
            throw new IllegalArgumentException("Điểm phải trong khoảng [0, 10]");
        }
    }

    private static void batBuoc(String tenTruong, String giaTri) {
        if (giaTri == null || giaTri.isBlank()) {
            throw new IllegalArgumentException(tenTruong + " không được để trống");
        }
    }
}
