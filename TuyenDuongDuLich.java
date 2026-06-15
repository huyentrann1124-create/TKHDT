package module4;

import java.util.ArrayList;
import java.util.List;

public class TuyenDuongDuLich extends VungKhongGian {
	private Diem tam;
	private double banKinhBaoVe;
	
	public TuyenDuongDuLich(Diem tam, double banKinhBaoVe) {
		super();
		this.tam = tam;
		this.banKinhBaoVe = banKinhBaoVe;
	}

	@Override
	public double tinhToanGiaoThoa(GeofenceDong geofence) {
		Diem tamDong = geofence.getTamHienTai();
		double Rdd = geofence.getBanKinhR();
		double d = tinhKhoangCach(tam, tamDong);
		double Soverlap = tinhDienTichGiaoNhau(d, banKinhBaoVe, Rdd);
		double Sd = Math.PI * Rdd * Rdd;
		double H = (Soverlap / Sd) * 100;
		return H;
	}

	private double tinhKhoangCach(Diem a, Diem b) {
		double dx = a.getKinhDo() - b.getKinhDo();
		double dy = a.getViDo() - b.getViDo();
		return Math.sqrt(dx * dx + dy * dy);
	}
	private double tinhDienTichGiaoNhau(
			double d, double Rt, double Rdd) {
		if (d >= Rt + Rdd) {
			return 0;
		}
		if (d <= Math.abs(Rt - Rdd)) {
			double rNho = Math.min(Rt, Rdd);
			return Math.PI * rNho * rNho;
		}
		double p1 = Rt * Rt * Math.acos((d * d + Rt * Rt - Rdd * Rdd) / (2 * d * Rt));
		double p2 = Rdd * Rdd * Math.acos((d * d + Rdd * Rdd - Rt * Rt) / (2 * d * Rdd));
		double p3 = 0.5 * Math.sqrt((d + Rt + Rdd) * (-d + Rt + Rdd) * (d - Rt + Rdd) * (d + Rdd - Rt));
		return p1 + p2 - p3;
	}
}