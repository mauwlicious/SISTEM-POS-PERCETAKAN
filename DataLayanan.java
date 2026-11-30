import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class FormDataLayanan extends JFrame {

    private JTextField txtId, txtNama, txtHarga;
    private JComboBox<String> cbKategori;
    private JButton btnTambah, btnUbah, btnHapus, btnBatal;
    private JTable table;
    private DefaultTableModel tableModel;

    public FormDataLayanan() {
        setTitle("Data Layanan");
        setSize(700, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        // Border garis tegas untuk TextField, Tombol, dan Tabel
        LineBorder borderGaris = new LineBorder(new Color(140, 140, 140), 1);

        // Judul Form
        JLabel lblTitle = new JLabel("DATA LAYANAN", SwingConstants.CENTER);
        lblTitle.setFont(new Font("SansSerif", Font.BOLD, 16));
        lblTitle.setBounds(0, 15, 700, 30);
        add(lblTitle);

        // 1. ID Layanan
        JLabel lblId = new JLabel("ID Layanan");
        lblId.setFont(new Font("SansSerif", Font.PLAIN, 13));
        lblId.setBounds(50, 60, 120, 25);
        add(lblId);

        txtId = new JTextField();
        txtId.setBounds(180, 60, 120, 28);
        txtId.setBorder(borderGaris); // Memberikan garis keliling yang jelas
        add(txtId);

        // 2. Nama Layanan
        JLabel lblNama = new JLabel("Nama Layanan");
        lblNama.setFont(new Font("SansSerif", Font.PLAIN, 13));
        lblNama.setBounds(50, 100, 120, 25);
        add(lblNama);

        txtNama = new JTextField();
        txtNama.setBounds(180, 100, 380, 28);
        txtNama.setBorder(borderGaris);
        add(txtNama);

        // 3. Harga
        JLabel lblHarga = new JLabel("Harga");
        lblHarga.setFont(new Font("SansSerif", Font.PLAIN, 13));
        lblHarga.setBounds(50, 140, 120, 25);
        add(lblHarga);

        txtHarga = new JTextField();
        txtHarga.setBounds(180, 140, 180, 28);
        txtHarga.setBorder(borderGaris);
        add(txtHarga);

        // 4. Kategori
        JLabel lblKategori = new JLabel("Kategori");
        lblKategori.setFont(new Font("SansSerif", Font.PLAIN, 13));
        lblKategori.setBounds(50, 180, 120, 25);
        add(lblKategori);

        String[] kategoriItems = {"Pilih Kategori", "Reguler", "Express", "VIP"};
        cbKategori = new JComboBox<>(kategoriItems);
        cbKategori.setBounds(180, 180, 180, 28);
        cbKategori.setBackground(Color.WHITE);
        cbKategori.setBorder(borderGaris);
        add(cbKategori);

        // 5. Tombol Aksi (Tanpa warna gradasi biru default Swing)
        btnTambah = buatTombolPolos("Tambah", 130, 230, borderGaris);
        add(btnTambah);

        btnUbah = buatTombolPolos("Ubah", 240, 230, borderGaris);
        add(btnUbah);

        btnHapus = buatTombolPolos("Hapus", 350, 230, borderGaris);
        add(btnHapus);

        btnBatal = buatTombolPolos("Batal", 460, 230, borderGaris);
        add(btnBatal);

        // 6. Tabel Data (Dengan garis vertikal pemisah kolom meskipun kosong)
        String[] columnNames = {"ID Layanan", "Nama Layanan", "Harga", "Kategori"};
        tableModel = new DefaultTableModel(columnNames, 0);
        
        table = new JTable(tableModel) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                // Menggambar garis vertikal pemisah kolom dari atas sampai bawah tabel
                g.setColor(new Color(180, 180, 180));
                int x = 0;
                for (int i = 0; i < getColumnCount() - 1; i++) {
                    x += getColumnModel().getColumn(i).getWidth();
                    g.drawLine(x - 1, 0, x - 1, getHeight());
                }
            }
        };
        
        table.setRowHeight(25);
        table.setShowGrid(true);
        table.setGridColor(new Color(180, 180, 180));
        table.setFillsViewportHeight(true); // Memastikan area tabel penuh sampai bawah
        table.setBackground(Color.WHITE);

        // Merapikan tampilan header tabel agar datar dan bergaris jelas
        table.getTableHeader().setBackground(Color.WHITE);
        table.getTableHeader().setFont(new Font("SansSerif", Font.PLAIN, 13));
        table.getTableHeader().setBorder(borderGaris);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(25, 280, 635, 135);
        scrollPane.setBorder(borderGaris);
        scrollPane.getViewport().setBackground(Color.WHITE);
        add(scrollPane);

        // --- EVENT LISTENERS ---

        btnTambah.addActionListener(e -> {
            if (validasiInput()) {
                tableModel.addRow(new Object[]{
                    txtId.getText(),
                    txtNama.getText(),
                    txtHarga.getText(),
                    cbKategori.getSelectedItem().toString()
                });
                bersihkanForm();
            }
        });

        btnUbah.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow != -1) {
                if (validasiInput()) {
                    tableModel.setValueAt(txtId.getText(), selectedRow, 0);
                    tableModel.setValueAt(txtNama.getText(), selectedRow, 1);
                    tableModel.setValueAt(txtHarga.getText(), selectedRow, 2);
                    tableModel.setValueAt(cbKategori.getSelectedItem().toString(), selectedRow, 3);
                    bersihkanForm();
                }
            } else {
                JOptionPane.showMessageDialog(this, "Pilih baris pada tabel yang ingin diubah!");
            }
        });

        btnHapus.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow != -1) {
                tableModel.removeRow(selectedRow);
                bersihkanForm();
            } else {
                JOptionPane.showMessageDialog(this, "Pilih baris pada tabel yang ingin dihapus!");
            }
        });

        btnBatal.addActionListener(e -> bersihkanForm());

        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int selectedRow = table.getSelectedRow();
                if (selectedRow != -1) {
                    txtId.setText(tableModel.getValueAt(selectedRow, 0).toString());
                    txtNama.setText(tableModel.getValueAt(selectedRow, 1).toString());
                    txtHarga.setText(tableModel.getValueAt(selectedRow, 2).toString());
                    cbKategori.setSelectedItem(tableModel.getValueAt(selectedRow, 3).toString());
                }
            }
        });
    }

    // Fungsi pembantu untuk membuat tombol polos tanpa warna gradasi
    private JButton buatTombolPolos(String teks, int x, int y, LineBorder border) {
        JButton btn = new JButton(teks);
        btn.setBounds(x, y, 95, 32);
        btn.setFont(new Font("SansSerif", Font.PLAIN, 13));
        btn.setBackground(new Color(230, 230, 230)); // Abu-abu muda polos seperti gambar contoh
        btn.setFocusPainted(false);
        btn.setBorder(border);
        return btn;
    }

    private boolean validasiInput() {
        if (txtId.getText().isEmpty() || txtNama.getText().isEmpty() || txtHarga.getText().isEmpty() || cbKategori.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(this, "Harap lengkapi semua data dan pilih kategori!");
            return false;
        }
        return true;
    }

    private void bersihkanForm() {
        txtId.setText("");
        txtNama.setText("");
        txtHarga.setText("");
        cbKategori.setSelectedIndex(0);
        table.clearSelection();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new FormDataLayanan().setVisible(true);
        });
    }
}
