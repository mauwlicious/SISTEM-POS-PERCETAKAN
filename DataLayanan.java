import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class DataLayanan extends JFrame {

    // Penyimpanan sementara di memori agar langsung sinkron dengan TransaksiFrame
    public static List<Layanan> daftarLayanan = new ArrayList<>();

    static {
        daftarLayanan.add(new Layanan(1, "Cetak Spanduk", 15000));
        daftarLayanan.add(new Layanan(2, "Cetak Stiker A3", 10000));
        daftarLayanan.add(new Layanan(3, "Cetak Brosur", 5000));
        daftarLayanan.add(new Layanan(4, "Cetak Skripsi", 25000));
    }

    private Akun adminAktif;
    private JTextField txtId, txtNama, txtHarga;
    private JTable table;
    private DefaultTableModel tableModel;

    // Konstruktor tanpa parameter (untuk uji coba langsung)
    public DataLayanan() {
        this(new Admin(1, "Administrator", "admin", "123"));
    }

    // Konstruktor utama dari LoginFrame
    public DataLayanan(Akun admin) {
        this.adminAktif = admin;

        setTitle("Kelola Data Layanan - Admin");
        setSize(650, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // --- HEADER ---
        JPanel panelHeader = new JPanel(new BorderLayout());
        panelHeader.setBorder(BorderFactory.createEmptyBorder(10, 15, 5, 15));

        JLabel lblJudul = new JLabel("KELOLA DATA LAYANAN");
        lblJudul.setFont(new Font("SansSerif", Font.BOLD, 16));
        panelHeader.add(lblJudul, BorderLayout.WEST);

        JPanel panelUser = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelUser.add(new JLabel("Admin: " + adminAktif.getNamaPengguna() + "  "));
        JButton btnLogout = new JButton("Logout");
        panelUser.add(btnLogout);
        panelHeader.add(panelUser, BorderLayout.EAST);

        add(panelHeader, BorderLayout.NORTH);

        // --- FORM & TOMBOL CRUD ---
        JPanel panelAtas = new JPanel(new BorderLayout(10, 10));
        panelAtas.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));

        JPanel panelForm = new JPanel(new GridLayout(3, 2, 10, 8));
        panelForm.add(new JLabel("ID Layanan:"));
        txtId = new JTextField();
        panelForm.add(txtId);

        panelForm.add(new JLabel("Nama Layanan:"));
        txtNama = new JTextField();
        panelForm.add(txtNama);

        panelForm.add(new JLabel("Harga Satuan (Rp):"));
        txtHarga = new JTextField();
        panelForm.add(txtHarga);

        panelAtas.add(panelForm, BorderLayout.CENTER);

        JPanel panelTombol = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        JButton btnTambah = new JButton("Tambah");
        JButton btnUbah = new JButton("Ubah");
        JButton btnHapus = new JButton("Hapus");
        JButton btnBatal = new JButton("Batal");

        panelTombol.add(btnTambah);
        panelTombol.add(btnUbah);
        panelTombol.add(btnHapus);
        panelTombol.add(btnBatal);
        panelAtas.add(panelTombol, BorderLayout.SOUTH);

        // --- TABEL LAYANAN ---
        String[] kolom = {"ID Layanan", "Nama Layanan", "Harga Satuan"};
        tableModel = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setRowHeight(24);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 15, 15, 15));

        JPanel panelTengah = new JPanel(new BorderLayout(10, 10));
        panelTengah.add(panelAtas, BorderLayout.NORTH);
        panelTengah.add(scrollPane, BorderLayout.CENTER);
        add(panelTengah, BorderLayout.CENTER);

        muatDataKeTabel();

        // --- EVENT LISTENERS ---
        btnTambah.addActionListener(e -> tambahLayanan());
        btnUbah.addActionListener(e -> ubahLayanan());
        btnHapus.addActionListener(e -> hapusLayanan());
        btnBatal.addActionListener(e -> bersihkanForm());

        btnLogout.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });

        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int baris = table.getSelectedRow();
                if (baris != -1) {
                    txtId.setText(tableModel.getValueAt(baris, 0).toString());
                    txtId.setEditable(false); // Kunci PK agar tidak berubah saat Ubah
                    txtNama.setText(tableModel.getValueAt(baris, 1).toString());
                    txtHarga.setText(tableModel.getValueAt(baris, 2).toString());
                }
            }
        });
    }

    private void muatDataKeTabel() {
        tableModel.setRowCount(0);
        // Nanti saat koneksi DB siap: ambil data via "SELECT * FROM layanan ORDER BY id_layanan"
        for (Layanan l : daftarLayanan) {
            tableModel.addRow(new Object[]{l.getIdLayanan(), l.getNamaLayanan(), (long) l.getHargaSatuan()});
        }
    }

    private void tambahLayanan() {
        if (!validasiInput()) return;

        int id = Integer.parseInt(txtId.getText().trim());
        String nama = txtNama.getText().trim();
        double harga = Double.parseDouble(txtHarga.getText().trim());

        for (Layanan l : daftarLayanan) {
            if (l.getIdLayanan() == id) {
                JOptionPane.showMessageDialog(this, "ID Layanan sudah digunakan!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }

        // Nanti saat koneksi DB siap: jalankan "INSERT INTO layanan (id_layanan, nama_layanan, harga_satuan) VALUES (?, ?, ?)"
        daftarLayanan.add(new Layanan(id, nama, harga));
        muatDataKeTabel();
        bersihkanForm();
    }

    private void ubahLayanan() {
        int baris = table.getSelectedRow();
        if (baris == -1) {
            JOptionPane.showMessageDialog(this, "Pilih baris layanan yang ingin diubah!");
            return;
        }
        if (!validasiInput()) return;

        int id = Integer.parseInt(txtId.getText().trim());
        String nama = txtNama.getText().trim();
        double harga = Double.parseDouble(txtHarga.getText().trim());

        // Nanti saat koneksi DB siap: jalankan "UPDATE layanan SET nama_layanan = ?, harga_satuan = ? WHERE id_layanan = ?"
        for (Layanan l : daftarLayanan) {
            if (l.getIdLayanan() == id) {
                l.setNamaLayanan(nama);
                l.setHargaSatuan(harga);
                break;
            }
        }

        muatDataKeTabel();
        bersihkanForm();
    }

    private void hapusLayanan() {
        int baris = table.getSelectedRow();
        if (baris == -1) {
            JOptionPane.showMessageDialog(this, "Pilih baris layanan yang ingin dihapus!");
            return;
        }

        int id = Integer.parseInt(tableModel.getValueAt(baris, 0).toString());

        // Nanti saat koneksi DB siap: jalankan "DELETE FROM layanan WHERE id_layanan = ?"
        daftarLayanan.removeIf(l -> l.getIdLayanan() == id);
        muatDataKeTabel();
        bersihkanForm();
    }

    private boolean validasiInput() {
        if (txtId.getText().trim().isEmpty() || txtNama.getText().trim().isEmpty() || txtHarga.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Semua kolom wajib diisi!");
            return false;
        }
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            double harga = Double.parseDouble(txtHarga.getText().trim());
            if (id <= 0 || harga < 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "ID dan Harga harus berupa angka yang valid!");
            return false;
        }
        return true;
    }

    private void bersihkanForm() {
        txtId.setText("");
        txtId.setEditable(true);
        txtNama.setText("");
        txtHarga.setText("");
        table.clearSelection();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DataLayanan().setVisible(true));
    }
}