package bai1303;
public class Invoice {
    private int id;
    private String maHoaDon;
    private double soTien;

    private static int idCounter = 1;

    public Invoice(String maHoaDon, double soTien) {
        this.id = idCounter++;
        this.maHoaDon = maHoaDon;
        this.soTien = soTien;
    }

    public Invoice(int id, String maHoaDon, double soTien) {
        this.id = id;
        this.maHoaDon = maHoaDon;
        this.soTien = soTien;
    }

    public int getId() {
        return id;
    }

    public String getMaHoaDon() {
        return maHoaDon;
    }

    public void setMaHoaDon(String maHoaDon) {
        this.maHoaDon = maHoaDon;
    }

    public double getSoTien() {
        return soTien;
    }

    public void setSoTien(double soTien) {
        this.soTien = soTien;
    }

    @Override
    public String toString() {
        return "ID : " + id + " , Mã hóa đơn: " + maHoaDon + ", Số tiền: " + soTien;
    }
}