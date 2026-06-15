package module4;

import java.util.List;

public class VungTinh extends VungKhongGian {
	private String maVung;
    private String loaiVung;
    private String hinhHoc;
    private int mucDoRuiRo;
    private Diem toaDo;
    
    
	public VungTinh(String maVung, String loaiVung, String hinhHoc, int mucDoRuiRo, Diem toaDo) {
		super();
		this.maVung = maVung;
		this.loaiVung = loaiVung;
		this.hinhHoc = hinhHoc;
		this.mucDoRuiRo = mucDoRuiRo;
		this.toaDo = toaDo;
	}
	public String getMaVung() {
		return maVung;
	}
	public void setMaVung(String maVung) {
		this.maVung = maVung;
	}
	public String getLoaiVung() {
		return loaiVung;
	}
	public void setLoaiVung(String loaiVung) {
		this.loaiVung = loaiVung;
	}
	public String getHinhHoc() {
		return hinhHoc;
	}
	public void setHinhHoc(String hinhHoc) {
		this.hinhHoc = hinhHoc;
	}
	public int getMucDoRuiRo() {
		return mucDoRuiRo;
	}
	public void setMucDoRuiRo(int mucDoRuiRo) {
		this.mucDoRuiRo = mucDoRuiRo;
	}
	public Diem getToaDo() {
		return toaDo;
	}
	public void setToaDo(Diem toaDo2) {
		this.toaDo = toaDo2;
	}
	@Override
	public double tinhToanGiaoThoa(GeofenceDong geofence) {
		// TODO Auto-generated method stub
		return 0;
	}
	public void setDiem(Diem diem) {
		// TODO Auto-generated method stub
		
	}

}
