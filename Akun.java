public abstract class Akun {
    private int idPengguna;
    private String namaPengguna;
    private String username;
    private String kataSandi;
    private String role;

    public Akun(int idPengguna, String namaPengguna, String username, String kataSandi, String role) {
        this.idPengguna = idPengguna;
        this.namaPengguna = namaPengguna;
        this.username = username;
        this.kataSandi = kataSandi;
        this.role = role;
    }

    public int getIdPengguna() { return idPengguna; }
    public String getNamaPengguna() { return namaPengguna; }
    public String getUsername() { return username; }
    public String getRole() { return role; }

    public boolean verifikasiSandi(String inputSandi) {
        return this.kataSandi != null && this.kataSandi.equals(inputSandi);
    }

    // Metode abstrak untuk membuka halaman sesuai peran (Polimorfisme)
    public abstract void bukaHalamanUtama();
}