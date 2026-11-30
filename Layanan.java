public class Layanan {
    private int idLayanan;
    private String namaLayanan;
    private double hargaSatuan;

    public Layanan(int idLayanan, String namaLayanan, double hargaSatuan) {
        this.idLayanan = idLayanan;
        this.namaLayanan = namaLayanan;
        this.hargaSatuan = hargaSatuan;
    }

    public int getIdLayanan() { return idLayanan; }
    public void setIdLayanan(int idLayanan) { this.idLayanan = idLayanan; }

    public String getNamaLayanan() { return namaLayanan; }
    public void setNamaLayanan(String namaLayanan) { this.namaLayanan = namaLayanan; }

    public double getHargaSatuan() { return hargaSatuan; }
    public void setHargaSatuan(double hargaSatuan) { this.hargaSatuan = hargaSatuan; }

    // Ditampilkan otomatis pada JComboBox di TransaksiFrame
    @Override
    public String toString() {
        return namaLayanan + " - Rp " + (long) hargaSatuan;
    }
}