package module4;

public class BoTinhToanBanKinh {	
	private static final double R_BASE = 5.0;
    public BoTinhToanBanKinh() {
	}

	public double tinhBanKinh(double k, double ODBA) {
        return R_BASE + k * ODBA;
    }
 
    public double getRBase() {
        return R_BASE;
    }
}

