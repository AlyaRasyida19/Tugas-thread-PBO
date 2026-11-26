import java.awt.*;
import java.math.BigDecimal;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class App extends JFrame {

    ProdukDAO dao = new ProdukDAO();

    JTextField[] input = new JTextField[5];

    String[] label = {
        "Kode Produk", "Nama Produk", "Harga", "Warna", "Ukuran"
    };

    DefaultTableModel model;
    JTable tabel;

    JButton tambah = new JButton("Tambah");
    JButton ubah = new JButton("Ubah");
    JButton hapus = new JButton("Hapus");
    JButton refresh = new JButton("Refresh");

    JLabel status = new JLabel("Status: Siap");

    public App() {

        setTitle("Data Produk Toko Pakaian");
        setSize(750, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel form = new JPanel(new GridLayout(5, 2, 5, 5));
        form.setBorder(BorderFactory.createTitledBorder("Form Produk"));

        for (int i = 0; i < 5; i++) {
            input[i] = new JTextField();
            form.add(new JLabel(label[i]));
            form.add(input[i]);
        }

        JPanel tombol = new JPanel();

        tombol.add(tambah);
        tombol.add(ubah);
        tombol.add(hapus);
        tombol.add(refresh);

        model = new DefaultTableModel(
            new String[]{"ID", "Kode", "Nama", "Harga", "Warna", "Ukuran"}, 0
        ) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabel = new JTable(model);

        JPanel isi = new JPanel(new BorderLayout(5, 5));
        isi.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        isi.add(form, BorderLayout.NORTH);
        isi.add(new JScrollPane(tabel), BorderLayout.CENTER);
        isi.add(tombol, BorderLayout.SOUTH);

        add(new JLabel("DATA PRODUK TOKO PAKAIAN",
            SwingConstants.CENTER), BorderLayout.NORTH);
        add(isi, BorderLayout.CENTER);
        add(status, BorderLayout.SOUTH);

        tambah.addActionListener(e -> tambahProduk());
        ubah.addActionListener(e -> ubahProduk());
        hapus.addActionListener(e -> hapusProduk());
        refresh.addActionListener(e -> muatData());

        tabel.getSelectionModel().addListSelectionListener(e -> {

            int baris = tabel.getSelectedRow();

            if (!e.getValueIsAdjusting() && baris != -1) {
                for (int i = 0; i < 5; i++) {
                    input[i].setText(
                        model.getValueAt(baris, i + 1).toString()
                    );
                }
            }
        });

        muatData();
    }
    Produk ambilProduk() {
        for (JTextField field : input) {
            if (field.getText().trim().isEmpty()) {
                throw new IllegalArgumentException(
                    "Semua data harus diisi!"
                );
            }
        }

        return new Produk(
            input[0].getText(),
            input[1].getText(),
            new BigDecimal(input[2].getText()),
            input[3].getText(),
            input[4].getText()
        );
    }

    interface TugasDatabase {
        List<Produk> jalankan() throws Exception;
    }

    void jalankanThread(String pesan, TugasDatabase tugas) {

        aturTombol(false);
        status.setText(pesan);

        new Thread(() -> {

            try {
                List<Produk> data = tugas.jalankan();

                SwingUtilities.invokeLater(() -> {

                    model.setRowCount(0);

                    for (Produk p : data) {
                        model.addRow(new Object[]{
                            p.getId(),
                            p.getKodeProduk(),
                            p.getNamaProduk(),
                            p.getHarga(),
                            p.getWarna(),
                            p.getUkuran()
                        });
                    }

                    aturTombol(true);
                    status.setText("Status: Berhasil!");
                });

            } catch (Exception e) {

                SwingUtilities.invokeLater(() -> {
                    aturTombol(true);
                    status.setText("Status: Gagal!");

                    JOptionPane.showMessageDialog(
                        this, e.getMessage()
                    );
                });
            }

        }).start();
    }

    void tambahProduk() {

        try {
            Produk p = ambilProduk();

            jalankanThread("Saving...", () -> {
                dao.tambahDenganTransaksi(p);
                return dao.tampilkanSemua();
            });

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    void ubahProduk() {

        int baris = tabel.getSelectedRow();

        if (baris == -1) {
            JOptionPane.showMessageDialog(this, "Pilih produk dahulu!");
            return;
        }

        try {
            int id = (int) model.getValueAt(baris, 0);
            Produk p = ambilProduk();

            Produk data = new Produk(
                id,
                p.getKodeProduk(),
                p.getNamaProduk(),
                p.getHarga(),
                p.getWarna(),
                p.getUkuran()
            );

            jalankanThread("Updating...", () -> {
                dao.ubah(data);
                return dao.tampilkanSemua();
            });

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    void hapusProduk() {

        int baris = tabel.getSelectedRow();

        if (baris == -1) {
            JOptionPane.showMessageDialog(this, "Pilih produk dahulu!");
            return;
        }

        int id = (int) model.getValueAt(baris, 0);

        if (JOptionPane.showConfirmDialog(
            this, "Hapus produk ini?"
        ) == JOptionPane.YES_OPTION) {

            jalankanThread("Deleting...", () -> {
                dao.hapus(id);
                return dao.tampilkanSemua();
            });
        }
    }

    void muatData() {

        jalankanThread("Loading...", () -> dao.tampilkanSemua());
    }

    void aturTombol(boolean aktif) {

        tambah.setEnabled(aktif);
        ubah.setEnabled(aktif);
        hapus.setEnabled(aktif);
        refresh.setEnabled(aktif);
    }
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new App().setVisible(true);
        });
    }
}
