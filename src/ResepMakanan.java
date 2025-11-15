import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

// Class untuk menyimpan data resep
class Resep {
    private String nama;
    private String bahan;
    private String langkah;

    public Resep(String nama, String bahan, String langkah) {
        this.nama = nama;
        this.bahan = bahan;
        this.langkah = langkah;
    }

    public String getNama() { return nama; }
    public String getBahan() { return bahan; }
    public String getLangkah() { return langkah; }

    @Override
    public String toString() { return nama; }
}

public class ResepMakanan extends JFrame {

    private ArrayList<Resep> daftarResep = new ArrayList<>();
    private DefaultListModel<Resep> modelList = new DefaultListModel<>();
    private JList<Resep> listResep = new JList<>(modelList);

    private JTextField fieldNama = new JTextField();
    private JTextArea fieldBahan = new JTextArea(5, 20);
    private JTextArea fieldLangkah = new JTextArea(5, 20);
    private JTextArea detailArea = new JTextArea();

    public ResepMakanan() {
        setTitle("Aplikasi Resep Makanan");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // ---------- TAB PANEL ----------
        JTabbedPane tabbedPane = new JTabbedPane();

        // ---- Tab Input Resep ----
        JPanel panelInput = new JPanel();
        panelInput.setLayout(new GridBagLayout());
        panelInput.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panelInput.setBackground(new Color(245, 245, 245));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);

        // Nama
        gbc.gridx = 0; gbc.gridy = 0;
        panelInput.add(new JLabel("Nama Resep:"), gbc);
        gbc.gridx = 1;
        panelInput.add(fieldNama, gbc);

        // Bahan
        gbc.gridx = 0; gbc.gridy = 1;
        panelInput.add(new JLabel("Bahan:"), gbc);
        gbc.gridx = 1;
        fieldBahan.setLineWrap(true);
        fieldBahan.setWrapStyleWord(true);
        panelInput.add(new JScrollPane(fieldBahan), gbc);

        // Langkah
        gbc.gridx = 0; gbc.gridy = 2;
        panelInput.add(new JLabel("Langkah:"), gbc);
        gbc.gridx = 1;
        fieldLangkah.setLineWrap(true);
        fieldLangkah.setWrapStyleWord(true);
        panelInput.add(new JScrollPane(fieldLangkah), gbc);

        // Tombol Tambah
        gbc.gridx = 1; gbc.gridy = 3;
        JButton btnTambah = new JButton("Tambah Resep");
        btnTambah.setBackground(new Color(0, 123, 255));
        btnTambah.setForeground(Color.WHITE);
        panelInput.add(btnTambah, gbc);

        tabbedPane.addTab("Tambah Resep", panelInput);

        // ---- Tab Daftar Resep ----
        JPanel panelDaftar = new JPanel(new BorderLayout(10, 10));
        panelDaftar.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        listResep.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        listResep.setFont(new Font("Arial", Font.PLAIN, 14));
        panelDaftar.add(new JScrollPane(listResep), BorderLayout.WEST);

        detailArea.setEditable(false);
        detailArea.setFont(new Font("Arial", Font.PLAIN, 14));
        panelDaftar.add(new JScrollPane(detailArea), BorderLayout.CENTER);

        tabbedPane.addTab("Daftar Resep", panelDaftar);

        add(tabbedPane, BorderLayout.CENTER);

        // ---------- EVENT ----------
        btnTambah.addActionListener(e -> {
            String nama = fieldNama.getText().trim();
            String bahan = fieldBahan.getText().trim();
            String langkah = fieldLangkah.getText().trim();

            if (nama.isEmpty() || bahan.isEmpty() || langkah.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Semua field harus diisi!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Resep resep = new Resep(nama, bahan, langkah);
            daftarResep.add(resep);
            modelList.addElement(resep);

            fieldNama.setText("");
            fieldBahan.setText("");
            fieldLangkah.setText("");

            JOptionPane.showMessageDialog(this, "Resep berhasil ditambahkan!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
        });

        listResep.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                Resep selected = listResep.getSelectedValue();
                if (selected != null) {
                    detailArea.setText(
                            "Nama: " + selected.getNama() + "\n\n" +
                            "Bahan:\n" + selected.getBahan() + "\n\n" +
                            "Langkah:\n" + selected.getLangkah()
                    );
                }
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ResepMakanan().setVisible(true));
    }
}
