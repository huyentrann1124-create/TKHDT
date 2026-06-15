package module4;

import java.util.ArrayList;
import java.util.List;

public class KhuDanCu extends VungKhongGian {
	private double banKinhBaoVe;
	private Diem tam;

	public KhuDanCu(Diem tam, double banKinhBaoVe) {
		this.banKinhBaoVe = banKinhBaoVe;
		this.tam = tam;
	}

	@Override
	public double tinhToanGiaoThoa(GeofenceDong geofence) {

		Diem tamDong = geofence.getTamHienTai();
		double Rdd = geofence.getBanKinhR();

		double d = tinhKhoangCach(tam, tamDong);

		double Soverlap = tinhDienTichGiaoNhau(d, banKinhBaoVe, Rdd);

		// Diện tích đa giác thay cho πR²
		double St = geofence.tinhDienTichDaGiac();

		if (St <= 0)
			return 0;

		double L = (Soverlap / St) * 100.0;

		return L;
	}

	private double tinhKhoangCach(Diem a, Diem b) {

		double dx = a.getKinhDo() - b.getKinhDo();
		double dy = a.getViDo() - b.getViDo();

		return Math.sqrt(dx * dx + dy * dy);
	}

	private double tinhDienTichGiaoNhau(double d, double Rt, double Rdd) {

		// Không giao nhau
		if (d >= Rt + Rdd) {
			return 0;
		}

		// Một hình nằm trong hình còn lại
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