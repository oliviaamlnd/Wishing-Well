import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class WishlistApp extends JFrame {
    private final WishlistManager manager = new WishlistManager();
    private final DefaultTableModel model =
            new DefaultTableModel(new Object[]{"Nama Barang", "Harga"}, 0) {
                public boolean isCellEditable(int r, int c) { return false; }
            };
    private final JTable table = new JTable(model);
    private final JTextField txtNama = new JTextField(15);
    private final JTextField txtHarga = new JTextField(8);
    private final JTextField txtBudget = new JTextField(10);
    private final JLabel lblInfo = new JLabel("Selamat datang! Isi form lalu klik Tambah.");
    private final NumberFormat rupiah = NumberFormat.getCurrencyInstance(new Locale("in", "ID"));
    private static final String FILE_CSV = "wishlist.csv";

    public WishlistApp() {
        super("✨ Wishing Well ✨");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        add(buatPanelForm(), BorderLayout.NORTH);
        table.setRowHeight(24);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(buatPanelBawah(), BorderLayout.SOUTH);

        table.getSelectionModel().addListSelectionListener(e -> isiFormDariBaris());
        muatOtomatis();
        setMinimumSize(new Dimension(700, 480));
        setSize(750, 520);
        setLocationRelativeTo(null);
    }

    private JPanel buatPanelForm() {
        JPanel baris1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        baris1.add(new JLabel("Nama:"));
        baris1.add(txtNama);
        baris1.add(new JLabel("Harga:"));
        baris1.add(txtHarga);

        JPanel baris2 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnUpdate = new JButton("✏️ Update");
        JButton btnHapus = new JButton("🗑️ Hapus");
        JButton btnTambah = new JButton("➕ Tambah");
        btnTambah.addActionListener(e -> tambahData());
        btnUpdate.addActionListener(e -> updateData());
        btnHapus.addActionListener(e -> hapusData());
        baris2.add(btnTambah);
        baris2.add(btnUpdate);
        baris2.add(btnHapus);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createTitledBorder("Data Wishlist"));
        panel.add(baris1);
        panel.add(baris2);
        return panel;
    }

    private JPanel buatPanelBawah() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnSimpan = new JButton("💾 Simpan CSV");
        JButton btnMuat = new JButton("📂 Muat CSV");
        btnSimpan.addActionListener(e -> simpanCsv());
        btnMuat.addActionListener(e -> muatCsv());

        panel.add(btnSimpan);
        panel.add(btnMuat);
        panel.add(new JLabel("   Budget:"));
        panel.add(txtBudget);
        JButton btnSaran = new JButton("💡 Cek Saran");
        btnSaran.addActionListener(e -> tampilkanSaran());
        panel.add(btnSaran);

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.add(panel, BorderLayout.NORTH);
        lblInfo.setForeground(new Color(0, 100, 0));
        lblInfo.setBorder(BorderFactory.createEmptyBorder(2, 10, 6, 10));
        wrapper.add(lblInfo, BorderLayout.SOUTH);
        return wrapper;
    }

    private void tambahData() {
        try {
            Wishlist w = bacaForm();
            manager.tambah(w);
            refreshTabel();
            info("Item \"" + w.getNama() + "\" berhasil ditambahkan.");
            kosongkanForm();
        } catch (WishlistException e) {
            gagal(e.getMessage());
        }
    }

    private void updateData() {
        int baris = table.getSelectedRow();
        if (baris == -1) { gagal("Pilih dulu baris yang mau diupdate."); return; }
        try {
            Wishlist w = bacaForm();
            manager.update(baris, w);
            refreshTabel();
            info("Data berhasil diupdate.");
        } catch (WishlistException e) {
            gagal(e.getMessage());
        }
    }

    private void hapusData() {
        int baris = table.getSelectedRow();
        if (baris == -1) { gagal("Pilih dulu baris yang mau dihapus."); return; }
        try {
            manager.hapus(baris);
            refreshTabel();
            info("Data berhasil dihapus.");
            kosongkanForm();
        } catch (WishlistException e) {
            gagal(e.getMessage());
        }
    }

    private Wishlist bacaForm() throws WishlistException {
        String nama = txtNama.getText().trim();
        if (nama.isEmpty()) throw new WishlistException("Nama tidak boleh kosong.");
        double harga;
        try {
            harga = Double.parseDouble(txtHarga.getText().trim());
        } catch (NumberFormatException e) {
            throw new WishlistException("Harga harus berupa angka.");
        }
        if (harga < 0) throw new WishlistException("Harga tidak boleh negatif.");
        return new Wishlist(nama, harga);
    }

    private void isiFormDariBaris() {
        int baris = table.getSelectedRow();
        if (baris == -1) return;
        Wishlist w = manager.getDaftar().get(baris);
        txtNama.setText(w.getNama());
        txtHarga.setText(String.valueOf(w.getHarga()));
    }

    private void kosongkanForm() {
        txtNama.setText(""); txtHarga.setText("");
    }

    // ---------- File CSV ----------
    private void simpanCsv() {
        try {
            manager.simpanKeCsv(FILE_CSV);
            info("Data tersimpan ke file " + FILE_CSV);
        } catch (IOException e) {
            gagal("Gagal menyimpan file: " + e.getMessage());
        }
    }

    private void muatCsv() {
        try {
            manager.muatDariCsv(FILE_CSV);
            refreshTabel();
            info("Data berhasil dimuat dari " + FILE_CSV);
        } catch (IOException e) {
            gagal("File belum ada / tidak bisa dibaca.");
        } catch (WishlistException e) {
            gagal("Isi file rusak: " + e.getMessage());
        }
    }

    private void muatOtomatis() {
        try {
            manager.muatDariCsv(FILE_CSV);
            refreshTabel();
        } catch (Exception e) {
            info("Belum ada data tersimpan, silakan mulai menambah wishlist.");
        }
    }

    private void tampilkanSaran() {
        double budget;
        try {
            budget = Double.parseDouble(txtBudget.getText().trim());
        } catch (NumberFormatException e) {
            gagal("Masukkan budget berupa angka dulu.");
            return;
        }
        List<Wishlist> saran = manager.saranSesuaiBudget(budget);
        if (saran.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Belum ada wishlist yang muat di budget ini.");
            return;
        }
        List<String> pilihan = new ArrayList<>();
        for (Wishlist w : saran) {
            pilihan.add("✔ " + w.getNama() + " (" + rupiah.format(w.getHarga()) + ")");
        }
        String isi = "Dengan budget " + rupiah.format(budget) + ", kamu bisa wujudkan salah satu dari:\n\n"
                + String.join("\n   atau\n", pilihan);
        JOptionPane.showMessageDialog(this, isi, "💡 Saran Wishlist", JOptionPane.INFORMATION_MESSAGE);
    }

    private void refreshTabel() {
        model.setRowCount(0);
        for (Wishlist w : manager.getDaftar()) {
            model.addRow(new Object[]{w.getNama(), rupiah.format(w.getHarga())});
        }
    }

    private void info(String pesan) {
        lblInfo.setForeground(new Color(0, 100, 0));
        lblInfo.setText("ℹ " + pesan);
    }

    private void gagal(String pesan) {
        lblInfo.setForeground(Color.RED);
        lblInfo.setText("⚠ " + pesan);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new WishlistApp().setVisible(true));
    }
}
