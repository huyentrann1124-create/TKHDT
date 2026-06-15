package module4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Test {
	public static void main(String[] args) {
		System.out.println(" Module 4 ");

		// Kho lưu trữ
		KhoLuuTruKhongGian kho = new KhoLuuTruKhongGian();

		// Các bộ xử lý
		BoAnhXaHeSoK boAnhXa = new BoAnhXaHeSoK();
		BoTinhToanBanKinh boTinhToan = new BoTinhToanBanKinh();
		BoPhanLoaiNguyCo boPhanLoai = new BoPhanLoaiNguyCo();

		// Singleton
		TrinhDieuPhoiTrungTam trungTam = TrinhDieuPhoiTrungTam.getInstance(kho, boAnhXa, boTinhToan, boPhanLoai);

		// TÍNH GEofence
		boAnhXa.capNhatK("CANH_BAO");
		double k = boAnhXa.layK();
		double odba = 90;
		double banKinhGeofence = trungTam.tinhBanKinhR(k, odba);
		System.out.println("Ban kinh Geofence: " + banKinhGeofence +"m");

		// TẠO GEOFENCE ĐỘNG

		GeofenceDong geofence = new GeofenceDong(new Diem(100, 100), banKinhGeofence, null);

		// TẠO TRẠM QUAN SÁT
		TramQuanSat tram = new TramQuanSat(new Diem(150, 120), 120);

		// TẠO KHU DÂN CƯ
		KhuDanCu khuDanCu = new KhuDanCu(new Diem(100, 100), 150);
		List<Diem> dsDinh = new ArrayList<>();
		dsDinh.add(new Diem(0, 0));
		dsDinh.add(new Diem(8, 0));
		dsDinh.add(new Diem(8, 6));
		dsDinh.add(new Diem(0, 6));

		// TẠO TUYẾN DU LỊCH
		TuyenDuongDuLich tuyen = new TuyenDuongDuLich(new Diem(180, 180), 100);
		// THÊM VÀO KHO
		kho.themVung(tram);
		kho.themVung(khuDanCu);
		kho.themVung(tuyen);

		// QUÉT GIAO THOA
		ArrayList<VungKhongGian> ds = trungTam.truyVanKhongGian();
		for (VungKhongGian v : ds) {
			double phanTram = trungTam.quetGiaoThoa(geofence, v);
			MucDoNguyCo mucDo = boPhanLoai.danhGia(phanTram);
			System.out.println(v.getClass().getSimpleName() + " -> " + phanTram + "% -> " + mucDo);
		}
	}
}