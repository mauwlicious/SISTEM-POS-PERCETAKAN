public class Kasir extends Akun {
    public Kasir(int idPengguna, String namaPengguna, String username, String kataSandi) {
        super(idPengguna, namaPengguna, username, kataSandi, "Kasir");
    }

    @Override
    public void bukaHalamanUtama() {
        new TransaksiFrame(this).setVisible(true);
    }
}