package vn.sof3041;

public class SinhVien {
    private final String maSV;
    private final String ten;
    private final int tuoi;
    private final float diemTrungBinh;
    private final int kyHoc;
    private final String chuyenNganh;

    public SinhVien(String maSV, String ten, int tuoi, float diemTrungBinh,
                    int kyHoc, String chuyenNganh) {
        this.maSV = maSV;
        this.ten = ten;
        this.tuoi = tuoi;
        this.diemTrungBinh = diemTrungBinh;
        this.kyHoc = kyHoc;
        this.chuyenNganh = chuyenNganh;
    }

    public String getMaSV() {
        return maSV;
    }

    public String getTen() {
        return ten;
    }

    public int getTuoi() {
        return tuoi;
    }

    public float getDiemTrungBinh() {
        return diemTrungBinh;
    }

    public int getKyHoc() {
        return kyHoc;
    }

    public String getChuyenNganh() {
        return chuyenNganh;
    }
}
