import javax.swing.*;

public class MainFrame extends JFrame {

    private JComboBox<String> cbMapel;
    private JTextField txtTugas, txtUTS, txtUAS;
    private JButton btnHitung;
    private JLabel lblHasil;

    public MainFrame() {
        setTitle("Aplikasi Penghitung Nilai");
        setSize(350, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblJudul = new JLabel("Aplikasi Penghitung Nilai");
        lblJudul.setBounds(80, 10, 200, 25);
        add(lblJudul);

        JLabel lblMapel = new JLabel("Mata Pelajaran");
        lblMapel.setBounds(30, 50, 100, 25);
        add(lblMapel);

        cbMapel = new JComboBox<>(new String[]{
            "Manajemen Proses Bisnis", "Pemrograman Berorientasi Objek", "Bahasa Indonesia", "Manajemen Basis Data", "Interaksi Manusia Komputer"
        });
        cbMapel.setBounds(150, 50, 150, 25);
        add(cbMapel);

        JLabel lblTugas = new JLabel("Nilai Tugas");
        lblTugas.setBounds(30, 80, 100, 25);
        add(lblTugas);

        txtTugas = new JTextField();
        txtTugas.setBounds(150, 80, 150, 25);
        add(txtTugas);

        JLabel lblUTS = new JLabel("Nilai UTS");
        lblUTS.setBounds(30, 110, 100, 25);
        add(lblUTS);

        txtUTS = new JTextField();
        txtUTS.setBounds(150, 110, 150, 25);
        add(txtUTS);

        JLabel lblUAS = new JLabel("Nilai UAS");
        lblUAS.setBounds(30, 140, 100, 25);
        add(lblUAS);

        txtUAS = new JTextField();
        txtUAS.setBounds(150, 140, 150, 25);
        add(txtUAS);

        btnHitung = new JButton("Hitung Nilai");
        btnHitung.setBounds(100, 180, 130, 30);
        add(btnHitung);

        lblHasil = new JLabel("Nilai Akhir: -");
        lblHasil.setBounds(100, 220, 200, 25);
        add(lblHasil);

        btnHitung.addActionListener(e -> hitungNilai());
    }

    private void hitungNilai() {
        try {
            double tugas = Double.parseDouble(txtTugas.getText());
            double uts = Double.parseDouble(txtUTS.getText());
            double uas = Double.parseDouble(txtUAS.getText());

            Pelajaran p = null;
            String pilih = cbMapel.getSelectedItem().toString();

            switch (pilih) {
                case "Manajemen Proses Bisnis":
                    p = new MPB();
                    break;
                case "Bahasa Indonesia":
                    p = new BI();
                    break;
                case "Pemrograman Berorientasi Objek":
                    p = new PBO();
                    break;
                case "Manajemen Basis Data":
                    p = new MBD();
                    break;
                case "Interaksi Manusia Komputer":
                    p = new IMK();
                    break;
            }

            double hasil = p.hitungNilai(tugas, uts, uas);
            lblHasil.setText("Nilai Akhir: " + hasil);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Input harus angka!");
        }
    }

    // MAIN
    public static void main(String[] args) {
        new MainFrame().setVisible(true);
    }
}