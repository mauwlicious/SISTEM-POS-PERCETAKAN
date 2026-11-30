import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.time.LocalDate;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class TransaksiFrame extends JFrame {

    private Akun kasirAktif;

    // Input Pelanggan & Pesanan
    private JTextField txtTanggal, txtNamaPelanggan, txtNoTelp, txtJumlah;
    private JComboBox<Layanan> cmbLayanan;

    // Keranjang (Detail Pesanan)
    private JTable tblDetail;
    private DefaultTableModel tableModel;

    // Pembayaran
    private JTextField txtTotalHarga, txtJumlahBayar, txtKembalian;
    private JComboBox<String> cmbMetodeBayar;
    private JLabel lblStatusBayar;

    // Konstruktor tanpa parameter (untuk uji coba langsung)
    public TransaksiFrame() {
        this(new Kasir(2, "Kasir Utama", "kasir", "123"));
    }

    // Konstruktor utama dari LoginFrame
    public TransaksiFrame(Akun kasir) {
        this.kasirAktif = kasir;

        setTitle("Transaksi POS Percetakan");
        setSize(880, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // --- HEADER ---
        JPanel panelHeader = new JPanel(new BorderLayout());
        panelHeader.setBorder(BorderFactory.createEmptyBorder(10, 15, 5, 15));

        JLabel lblJudul = new JLabel("TRANSAKSI PESANAN & POS");
        lblJudul.setFont(new Font("SansSerif", Font.BOLD, 16));
        panelHeader.add(lblJudul, BorderLayout.WEST);

        JPanel panelInfoKasir = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelInfoKasir.add(new JLabel("Kasir: " + kasirAktif.getNamaPengguna() + "  "));
        JButton btnLogout = new JButton("Logout");
        panelInfoKasir.add(btnLogout);
        panelHeader.add(panelInfoKasir, BorderLayout.EAST);

        add(panelHeader, BorderLayout.NORTH);

        // --- KONTEN UTAMA (2 KOLOM: KIRI INPUT, KANAN KERANJANG & BAYAR) ---
        JPanel panelUtama = new JPanel(new GridLayout(1, 2, 15, 0));
        panelUtama.setBorder(BorderFactory.createEmptyBorder(5, 15, 15, 15));

        // 1. PANEL KIRI: DATA PELANGGAN & ITEM LAYANAN
        JPanel panelKiri = new JPanel(new BorderLayout(10, 10));
        panelKiri.setBorder(BorderFactory.createTitledBorder("Input Pesanan"));

        JPanel formKiri = new JPanel(new GridLayout(5, 2, 8, 10));
        formKiri.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        formKiri.add(new JLabel("Tanggal (YYYY-MM-DD):"));
        txtTanggal = new JTextField(LocalDate.now().toString());
        txtTanggal.setEditable(false);
        formKiri.add(txtTanggal);

        formKiri.add(new JLabel("Nama Pelanggan:"));
        txtNamaPelanggan = new JTextField();
        formKiri.add(txtNamaPelanggan);

        formKiri.add(new JLabel("No. Telepon:"));
        txtNoTelp = new JTextField();
        formKiri.add(txtNoTelp);

        formKiri.add(new JLabel("Pilih Layanan:"));
        cmbLayanan = new JComboBox<>(DataLayanan.daftarLayanan.toArray(new Layanan[0]));
        formKiri.add(cmbLayanan);

        formKiri.add(new JLabel("Jumlah Cetak:"));
        txtJumlah = new JTextField();
        formKiri.add(txtJumlah);

        panelKiri.add(formKiri, BorderLayout.NORTH);

        JPanel tombolItem = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton btnTambahItem = new JButton("Tambah Item");
        JButton btnHapusItem = new JButton("Hapus Item");
        tombolItem.add(btnTambahItem);
        tombolItem.add(btnHapusItem);
        panelKiri.add(tombolItem, BorderLayout.CENTER);

        // 2. PANEL KANAN: TABEL DETAIL & PEMBAYARAN
        JPanel panelKanan = new JPanel(new BorderLayout(10, 10));
        panelKanan.setBorder(BorderFactory.createTitledBorder("Keranjang & Pembayaran"));

        String[] kolom = {"ID", "Nama Layanan", "Harga", "Jumlah", "Subtotal"};
        tableModel = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblDetail = new JTable(tableModel);
        tblDetail.setRowHeight(24);
        panelKanan.add(new JScrollPane(tblDetail), BorderLayout.CENTER);

        // Form Pembayaran di Bawah Tabel
        JPanel panelBayar = new JPanel(new BorderLayout(5, 8));
        JPanel formBayar = new JPanel(new GridLayout(5, 2, 8, 6));

        formBayar.add(new JLabel("Total Harga (Rp):"));
        txtTotalHarga = new JTextField("0");
        txtTotalHarga.setEditable(false);
        txtTotalHarga.setFont(new Font("SansSerif", Font.BOLD, 13));
        formBayar.add(txtTotalHarga);

        formBayar.add(new JLabel("Metode Bayar:"));
        cmbMetodeBayar = new JComboBox<>(new String[]{"Tunai", "QRIS", "Transfer"});
        formBayar.add(cmbMetodeBayar);

        formBayar.add(new JLabel("Jumlah Bayar (Rp):"));
        txtJumlahBayar = new JTextField();
        formBayar.add(txtJumlahBayar);

        formBayar.add(new JLabel("Kembalian (Rp):"));
        txtKembalian = new JTextField("0");
        txtKembalian.setEditable(false);
        formBayar.add(txtKembalian);

        formBayar.add(new JLabel("Status Pembayaran:"));
        lblStatusBayar = new JLabel("-");
        lblStatusBayar.setFont(new Font("SansSerif", Font.BOLD, 12));
        formBayar.add(lblStatusBayar);

        panelBayar.add(formBayar, BorderLayout.CENTER);

        JPanel tombolTransaksi = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        JButton btnProses = new JButton("Proses Transaksi");
        JButton btnBatal = new JButton("Batal");
        tombolTransaksi.add(btnProses);
        tombolTransaksi.add(btnBatal);
        panelBayar.add(tombolTransaksi, BorderLayout.SOUTH);

        panelKanan.add(panelBayar, BorderLayout.SOUTH);

        panelUtama.add(panelKiri);
        panelUtama.add(panelKanan);
        add(panelUtama, BorderLayout.CENTER);

        // --- EVENT LISTENERS ---
        btnTambahItem.addActionListener(e -> tambahItem());
        btnHapusItem.addActionListener(e -> hapusItem());
        btnProses.addActionListener(e -> prosesTransaksi());
        btnBatal.addActionListener(e -> resetForm());

        btnLogout.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });

        // Hitung otomatis kembalian & status (Lunas / DP) saat nominal bayar diketik
        txtJumlahBayar.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                hitungKembalian();
            }
        });
    }

    private void tambahItem() {
        Layanan layanan = (Layanan) cmbLayanan.getSelectedItem();
        if (layanan == null) {
            JOptionPane.showMessageDialog(this, "Belum ada data layanan!");
            return;
        }

        int jumlah;
        try {
            jumlah = Integer.parseInt(txtJumlah.getText().trim());
            if (jumlah <= 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Masukkan jumlah cetak yang valid (> 0)!");
            return;
        }

        long harga = (long) layanan.getHargaSatuan();
        long subtotal = harga * jumlah;

        tableModel.addRow(new Object[]{
            layanan.getIdLayanan(),
            layanan.getNamaLayanan(),
            harga,
            jumlah,
            subtotal
        });

        txtJumlah.setText("");
        hitungTotal();
    }

    private void hapusItem() {
        int baris = tblDetail.getSelectedRow();
        if (baris != -1) {
            tableModel.removeRow(baris);
            hitungTotal();
        } else {
            JOptionPane.showMessageDialog(this, "Pilih item di tabel yang ingin dihapus!");
        }
    }

    private void hitungTotal() {
        long total = 0;
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            total += Long.parseLong(tableModel.getValueAt(i, 4).toString());
        }
        txtTotalHarga.setText(String.valueOf(total));
        hitungKembalian();
    }

    private void hitungKembalian() {
        long total = Long.parseLong(txtTotalHarga.getText());
        if (total == 0 || txtJumlahBayar.getText().trim().isEmpty()) {
            txtKembalian.setText("0");
            lblStatusBayar.setText("-");
            return;
        }

        try {
            long bayar = Long.parseLong(txtJumlahBayar.getText().trim());
            if (bayar >= total) {
                txtKembalian.setText(String.valueOf(bayar - total));
                lblStatusBayar.setText("Lunas");
            } else {
                txtKembalian.setText("0");
                lblStatusBayar.setText("DP");
            }
        } catch (NumberFormatException e) {
            txtKembalian.setText("0");
            lblStatusBayar.setText("Input tidak valid");
        }
    }

    private void prosesTransaksi() {
        if (txtNamaPelanggan.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama pelanggan wajib diisi!");
            return;
        }
        if (tableModel.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "Keranjang pesanan masih kosong!");
            return;
        }

        long totalHarga = Long.parseLong(txtTotalHarga.getText());
        long jumlahBayar;
        try {
            jumlahBayar = Long.parseLong(txtJumlahBayar.getText().trim());
            if (jumlahBayar <= 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Masukkan nominal jumlah bayar yang valid (> 0)!");
            return;
        }

        long kembalian = Long.parseLong(txtKembalian.getText());
        String statusBayar = lblStatusBayar.getText();
        String metodeBayar = cmbMetodeBayar.getSelectedItem().toString();

        /*
         * =========================================================================
         * TITIK INTEGRASI DATABASE POSTGRESQL (SESUAI ALUR PROPOSAL HALAMAN 11-12)
         * =========================================================================
         * 1. INSERT INTO pelanggan (nama_pelanggan, no_telp) VALUES (?, ?) RETURNING id_pelanggan;
         * 2. INSERT INTO pesanan (id_pengguna, id_pelanggan, tanggal_pesanan, status_pesanan, total_harga)
         *    VALUES (kasirAktif.getIdPengguna(), idPelanggan, CURRENT_DATE, 'Antre', totalHarga) RETURNING id_pesanan;
         * 3. Looping setiap baris di tableModel:
         *    INSERT INTO detail_pesanan (id_pesanan, id_layanan, jumlah, harga_satuan, subtotal) VALUES (...);
         * 4. INSERT INTO pembayaran (id_pesanan, tanggal_pembayaran, metode_pembayaran, jumlah_bayar, kembalian, status_pembayaran)
         *    VALUES (idPesanan, NOW(), metodeBayar, jumlahBayar, kembalian, statusBayar);
         */

        String ringkasan = "Transaksi Berhasil Disimpan!\n"
                + "Kasir: " + kasirAktif.getNamaPengguna() + " (ID: " + kasirAktif.getIdPengguna() + ")\n"
                + "Pelanggan: " + txtNamaPelanggan.getText() + "\n"
                + "Total Harga: Rp " + totalHarga + "\n"
                + "Metode: " + metodeBayar + " | Bayar: Rp " + jumlahBayar + "\n"
                + "Kembalian: Rp " + kembalian + " (" + statusBayar + ")";

        JOptionPane.showMessageDialog(this, ringkasan, "Sukses", JOptionPane.INFORMATION_MESSAGE);
        resetForm();
    }

    private void resetForm() {
        txtNamaPelanggan.setText("");
        txtNoTelp.setText("");
        txtJumlah.setText("");
        tableModel.setRowCount(0);
        txtTotalHarga.setText("0");
        txtJumlahBayar.setText("");
        txtKembalian.setText("0");
        lblStatusBayar.setText("-");
        cmbMetodeBayar.setSelectedIndex(0);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TransaksiFrame().setVisible(true));
    }
}