import java.awt.*;
import javax.swing.*;

public class LoginFrame extends JFrame {

    private JTextField txtUsername;
    private JPasswordField txtPassword;

    public LoginFrame() {
        setTitle("Login - POS Percetakan");
        setSize(380, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(new BorderLayout(10, 10));

        // Judul
        JLabel lblJudul = new JLabel("Sistem Manajemen POS Percetakan", SwingConstants.CENTER);
        lblJudul.setFont(new Font("SansSerif", Font.BOLD, 15));
        lblJudul.setBorder(BorderFactory.createEmptyBorder(15, 10, 5, 10));
        add(lblJudul, BorderLayout.NORTH);

        // Form Input
        JPanel panelForm = new JPanel(new GridLayout(2, 2, 10, 12));
        panelForm.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));

        panelForm.add(new JLabel("Username:"));
        txtUsername = new JTextField();
        panelForm.add(txtUsername);

        panelForm.add(new JLabel("Password:"));
        txtPassword = new JPasswordField();
        panelForm.add(txtPassword);

        add(panelForm, BorderLayout.CENTER);

        // Tombol
        JPanel panelTombol = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        JButton btnLogin = new JButton("Login");
        JButton btnBatal = new JButton("Batal");
        panelTombol.add(btnLogin);
        panelTombol.add(btnBatal);
        add(panelTombol, BorderLayout.SOUTH);

        // Aksi Tombol Login
        btnLogin.addActionListener(e -> prosesLogin());

        // Aksi Tombol Batal
        btnBatal.addActionListener(e -> {
            txtUsername.setText("");
            txtPassword.setText("");
            txtUsername.requestFocus();
        });
    }

    private void prosesLogin() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Username dan Password harus diisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Akun akun = autentikasi(username, password);

        if (akun != null) {
            JOptionPane.showMessageDialog(this, "Selamat datang, " + akun.getNamaPengguna() + " (" + akun.getRole() + ")");
            akun.bukaHalamanUtama(); // Membuka DataLayanan (Admin) atau TransaksiFrame (Kasir)
            dispose(); // Menutup jendela Login
        } else {
            JOptionPane.showMessageDialog(this, "Username atau Password salah!", "Login Gagal", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Method penghubung ke tabel 'pengguna' di PostgreSQL
    private Akun autentikasi(String username, String password) {
        /*
         * NANTI SAAT KONEKSI POSTGRESQL SUDAH SIAP, GANTI DENGAN QUERY INI:
         * String sql = "SELECT * FROM pengguna WHERE username = ?";
         * Jika ditemukan, buat objek new Admin(...) atau new Kasir(...) lalu cek akun.verifikasiSandi(password)
         */

        // Simulasi akun sementara sebelum database dihubungkan:
        if (username.equals("admin")) {
            Akun admin = new Admin(1, "Administrator", "admin", "123");
            if (admin.verifikasiSandi(password)) return admin;
        } else if (username.equals("kasir")) {
            Akun kasir = new Kasir(2, "Kasir Utama", "kasir", "123");
            if (kasir.verifikasiSandi(password)) return kasir;
        }
        return null;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}