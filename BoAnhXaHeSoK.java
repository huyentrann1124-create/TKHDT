package module4;

public class BoAnhXaHeSoK {
	private double k;

    public BoAnhXaHeSoK(double k) {
		super();
		this.k = k;
	}

	public BoAnhXaHeSoK() {
        k = 1.0;
    }

    public void capNhatK(String hanhVi) {
        switch (hanhVi.toUpperCase()) {
            case "NORMAL": k = 1.0;
                break;
            case "CANH_BAO":k = 2.0;
                break;
            case "NGUY_CAP":k = 4.0;
                break;
            default: k = 1.0;
        }
    }
    public double layK() {
        return k;
    }
}
