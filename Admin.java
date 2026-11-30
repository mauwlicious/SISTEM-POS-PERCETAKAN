public class Admin extends Akun {
    public Admin(int idPengguna, String namaPengguna, String username, String kataSandi) {
        super(idPengguna, namaPengguna, username, kataSandi, "Admin");
    }

    @Override
    public void bukaHalamanUtama() {
        new DataLayanan(this).setVisible(true);
    }
}