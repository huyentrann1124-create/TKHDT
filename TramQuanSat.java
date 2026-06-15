package module4;

public class TramQuanSat extends VungKhongGian {
	private double banKinhBaoVe;
	private Diem tam;

	public TramQuanSat(Diem tam, double banKinhBaoVe) {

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
		double I = (Soverlap / Sd) * 100;
		return I;
	}

	private double tinhKhoangCach(Diem a, Diem b) {
		double dx = a.getKinhDo() - b.getKinhDo();
		double dy = a.getViDo() - b.getViDo();
		return Math.sqrt(dx * dx + dy * dy);
	}

	private double tinhDienTichGiaoNhau(double d, double Rt, double Rd) {
		if (d >= Rt + Rd) {
			return 0;
		}

		if (d <= Math.abs(Rt - Rd)) {
			double rNho = Math.min(Rt, Rd);
			return Math.PI * rNho * rNho;
		}

		double p1 = Rt * Rt * Math.acos((d * d + Rt * Rt - Rd * Rd) / (2 * d * Rt));
		double p2 = Rd * Rd * Math.acos((d * d + Rd * Rd - Rt * Rt) / (2 * d * Rd));
		double p3 = 0.5 * Math.sqrt((d + Rt + Rd) * (-d + Rt + Rd) * (d - Rt + Rd) * (d + Rd - Rt));
		return p1 + p2 - p3;
	}
}