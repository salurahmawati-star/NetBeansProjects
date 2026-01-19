package kursusmobilfiks;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class KursusMobilGUI extends JFrame {

    private final JTextField txtNama;
    private final JTextField txtUmur;
    private final JTextField txtPertemuan;
    private final JTextField txtHapusNama;
    private final JComboBox<String> cbJenisMobil;
    private final JTextArea areaOutput;

    public KursusMobilGUI() {

        setTitle("Aplikasi Pendaftaran Kursus Mobil");
        setSize(750, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(245, 247, 250));

        /* ================= HEADER ================= */
        JPanel panelHeader = new JPanel();
        panelHeader.setBackground(new Color(52, 152, 219));
        panelHeader.setBorder(new EmptyBorder(20, 10, 20, 10));

        JLabel lblJudul = new JLabel("APLIKASI PENDAFTARAN KURSUS MOBIL");
        lblJudul.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblJudul.setForeground(Color.WHITE);
        panelHeader.add(lblJudul);

        add(panelHeader, BorderLayout.NORTH);

        /* ================= PANEL INPUT ================= */
        JPanel panelInput = new JPanel(new GridLayout(5, 2, 15, 20));
        panelInput.setBackground(Color.WHITE);

        panelInput.setBorder(BorderFactory.createCompoundBorder(
                new EmptyBorder(15, 20, 15, 20),
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(new Color(52, 152, 219), 2),
                        "Input Data Peserta"
                )
        ));
        panelInput.add(new JLabel("Nama Peserta"));
        txtNama = new JTextField();
        panelInput.add(txtNama);

        panelInput.add(new JLabel("Umur"));
        txtUmur = new JTextField();
        panelInput.add(txtUmur);

        panelInput.add(new JLabel("Jenis Mobil"));
        cbJenisMobil = new JComboBox<>(new String[]{"Manual", "Matic"});
        panelInput.add(cbJenisMobil);

        panelInput.add(new JLabel("Jumlah Pertemuan"));
        txtPertemuan = new JTextField();
        panelInput.add(txtPertemuan);

        panelInput.add(new JLabel("Hapus (Nama)"));
        txtHapusNama = new JTextField();
        panelInput.add(txtHapusNama);

        /* ================= OUTPUT ================= */
        areaOutput = new JTextArea(12, 60);
        areaOutput.setEditable(false);
        areaOutput.setFont(new Font("Consolas", Font.PLAIN, 14));
        areaOutput.setLineWrap(true);
        areaOutput.setWrapStyleWord(true);
        areaOutput.setBorder(new EmptyBorder(10, 10, 10, 10));

        JScrollPane scroll = new JScrollPane(areaOutput);
        scroll.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(52, 152, 219), 2),
                "Output Data"
        ));

        JPanel panelOutput = new JPanel(new BorderLayout());
        panelOutput.setBackground(new Color(245, 247, 250));
        panelOutput.setBorder(new EmptyBorder(10, 20, 10, 20));
        panelOutput.add(scroll, BorderLayout.CENTER);

        /* ================= PANEL TENGAH ================= */
        JPanel panelTengah = new JPanel();
        panelTengah.setLayout(new BoxLayout(panelTengah, BoxLayout.Y_AXIS));
        panelTengah.setBackground(new Color(245, 247, 250));

        panelInput.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelOutput.setAlignmentX(Component.CENTER_ALIGNMENT);

        panelTengah.add(panelInput);
        panelTengah.add(Box.createVerticalStrut(20));
        panelTengah.add(panelOutput);

        add(panelTengah, BorderLayout.CENTER);

        /* ================= BUTTON ================= */
        JButton btnTambah = new JButton("Tambah");
        JButton btnReset = new JButton("Reset");
        JButton btnTampil = new JButton("Tampilkan Semua");
        JButton btnHapus = new JButton("Hapus");

        Font fontBtn = new Font("Segoe UI", Font.BOLD, 14);

        JButton[] buttons = {btnTambah, btnReset, btnTampil, btnHapus};
        for (JButton b : buttons) {
            b.setFont(fontBtn);
            b.setFocusPainted(false);
        }

        btnTambah.setBackground(new Color(46, 204, 113));
        btnReset.setBackground(new Color(241, 196, 15));
        btnTampil.setBackground(new Color(52, 152, 219));
        btnHapus.setBackground(new Color(231, 76, 60));

        btnTambah.setForeground(Color.WHITE);
        btnTampil.setForeground(Color.WHITE);
        btnHapus.setForeground(Color.WHITE);

        JPanel panelBawah = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
        panelBawah.setBackground(new Color(245, 247, 250));
        panelBawah.setBorder(new EmptyBorder(10, 10, 15, 10));

        panelBawah.add(btnTambah);
        panelBawah.add(btnReset);
        panelBawah.add(btnTampil);
        panelBawah.add(btnHapus);

        add(panelBawah, BorderLayout.SOUTH);

        /* ================= EVENT ================= */
        btnTambah.addActionListener(e -> tambahPeserta());
        btnReset.addActionListener(e -> resetForm());
        btnTampil.addActionListener(e -> tampilkanSemua());
        btnHapus.addActionListener(e -> hapusPeserta());
    }

    /* ================= INSERT ================= */
    private void tambahPeserta() {
        try {
            DataKursusMobil p = new DataKursusMobil();

            p.setNama(txtNama.getText());
            p.setUmur(Integer.parseInt(txtUmur.getText()));
            p.setJenisMobil(cbJenisMobil.getSelectedItem().toString());
            p.setJumlahPertemuan(Integer.parseInt(txtPertemuan.getText()));

            Connection con = KoneksiDB.getConnection();

            String sql = "INSERT INTO peserta_kursus " +
                    "(nama, umur, jenis_mobil, jumlah_pertemuan, biaya, diskon, total_bayar) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, p.getNama());
            ps.setInt(2, p.getUmur());
            ps.setString(3, p.getJenisMobil());
            ps.setInt(4, p.getJumlahPertemuan());
            ps.setInt(5, p.hitungBiaya());
            ps.setInt(6, p.hitungDiskon());
            ps.setInt(7, p.hitungTotalSetelahDiskon());

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Data berhasil disimpan");
            resetForm();
            
        } 
        catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    /* ================= SELECT ================= */
    private void tampilkanSemua() {
        areaOutput.setText("");

        try {
            Connection con = KoneksiDB.getConnection();
            String sql = "SELECT * FROM peserta_kursus ORDER BY id ASC";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            areaOutput.append("=========== DAFTAR PESERTA ===========\n\n");

            while (rs.next()) {
                areaOutput.append(
                        "ID            : " + rs.getInt("id") + "\n" +
                        "Nama          : " + rs.getString("nama") + "\n" +
                        "Umur          : " + rs.getInt("umur") + "\n" +
                        "Jenis Mobil   : " + rs.getString("jenis_mobil") + "\n" +
                        "Pertemuan     : " + rs.getInt("jumlah_pertemuan") + "\n" +
                        "Biaya         : Rp " + rs.getInt("biaya") + "\n" +
                        "Diskon        : Rp " + rs.getInt("diskon") + "\n" +
                        "Total Bayar   : Rp " + rs.getInt("total_bayar") + "\n" +
                        "------------------------------------\n"
                );
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    /* ================= DELETE ================= */
    private void hapusPeserta() {
        String nama = txtHapusNama.getText().trim();

        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Masukkan nama!");
            return;
        }

        try {
            Connection con = KoneksiDB.getConnection();
            String sql = "DELETE FROM peserta_kursus WHERE LOWER(nama)=LOWER(?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, nama);

            if (ps.executeUpdate() > 0) {
                JOptionPane.showMessageDialog(this, "Data berhasil dihapus");
                tampilkanSemua();
                txtHapusNama.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Nama tidak ditemukan");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    /* ================= RESET ================= */
    private void resetForm() {
        txtNama.setText("");
        txtUmur.setText("");
        txtPertemuan.setText("");
        txtHapusNama.setText("");
        cbJenisMobil.setSelectedIndex(0);
    }

    /* ================= MAIN ================= */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new KursusMobilGUI().setVisible(true));
    }
}
