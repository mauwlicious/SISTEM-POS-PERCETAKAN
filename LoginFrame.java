import java.awt.*;
import javax.swing.*;

public class LoginFrame extends JFrame {

    // Komponen input
    private JTextField txtUsername;
    private JPasswordField txtPassword;

    // Konstruktor
    public LoginFrame() {

        setTitle("Login");
        setSize(420, 320);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Panel utama
        JPanel panelUtama = new JPanel();
        panelUtama.setLayout(new BorderLayout());
        panelUtama.setBackground(Color.WHITE);

        // Panel judul
        JPanel panelJudul = new JPanel();
        panelJudul.setBackground(Color.WHITE);
        panelJudul.setLayout(new GridLayout(2, 1));

        JLabel lblJudul = new JLabel(
            "Sistem Manajemen",
            SwingConstants.CENTER
        );

        JLabel lblSubJudul = new JLabel(
            "Transaksi POS Percetakan",
            SwingConstants.CENTER
        );

        lblJudul.setFont(new Font("Arial", Font.BOLD, 18));
        lblSubJudul.setFont(new Font("Arial", Font.BOLD, 16));

        panelJudul.add(lblJudul);
        panelJudul.add(lblSubJudul);

        // Panel form
        JPanel panelForm = new JPanel(new GridBagLayout());
        panelForm.setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Label Username
        JLabel lblUsername = new JLabel("Username");
        txtUsername = new JTextField(18);

        gbc.gridx = 0;
        gbc.gridy = 0;
        panelForm.add(lblUsername, gbc);

        gbc.gridx = 1;
        panelForm.add(txtUsername, gbc);

        // Label Password
        JLabel lblPassword = new JLabel("Password");
        txtPassword = new JPasswordField(18);

        gbc.gridx = 0;
        gbc.gridy = 1;
        panelForm.add(lblPassword, gbc);

        gbc.gridx = 1;
        panelForm.add(txtPassword, gbc);
     
        // Panel tombol
       
        JPanel panelTombol = new JPanel();
        panelTombol.setBackground(Color.WHITE);
        panelTombol.setLayout(new GridBagLayout());

        JButton btnLogin = new JButton("Login");
        JButton btnBatal = new JButton("Batal");

        btnLogin.setPreferredSize(new Dimension(100, 30));
        btnBatal.setPreferredSize(new Dimension(100, 30));

        GridBagConstraints gbcTombol = new GridBagConstraints();
        gbcTombol.gridx = 0;
        gbcTombol.insets = new Insets(4, 0, 4, 0);

        gbcTombol.gridy = 0;
        panelTombol.add(btnLogin, gbcTombol);

        gbcTombol.gridy = 1;
        panelTombol.add(btnBatal, gbcTombol);


        // Aksi tombol Login
        btnLogin.addActionListener(e -> {

            String username = txtUsername.getText();
            String password = new String(
                txtPassword.getPassword()
            );

            if (username.isEmpty() || password.isEmpty()) {

                JOptionPane.showMessageDialog(
                    this,
                    "Username dan Password harus diisi!",
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE
                );

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "Berhasil Login" 
                    
                );

            }
        });

        // Aksi tombol Batal
        btnBatal.addActionListener(e -> {
            txtUsername.setText("");
            txtPassword.setText("");
            txtUsername.requestFocus();
        });

        // Menggabungkan panel
        panelUtama.add(panelJudul, BorderLayout.NORTH);
        panelUtama.add(panelForm, BorderLayout.CENTER);
        panelUtama.add(panelTombol, BorderLayout.SOUTH);

        add(panelUtama);

        setVisible(true);
    }

    // Main method
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new LoginFrame();
        });

    }
}
