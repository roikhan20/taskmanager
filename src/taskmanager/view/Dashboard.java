package taskmanager.view;

import taskmanager.database.TugasDAO;
import taskmanager.model.Mahasiswa;
import taskmanager.model.Tugas;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class Dashboard extends javax.swing.JFrame {

    private DefaultTableModel model;
    private Mahasiswa mahasiswa;          // mahasiswa yang sedang login
    private int selectedId = -1;         // id tugas yang sedang diedit (-1 = mode tambah)

    public Dashboard(Mahasiswa mahasiswa) {
        this.mahasiswa = mahasiswa;
        initComponents();
        setLocationRelativeTo(null);
        setTitle("Task Manager – " + mahasiswa.getNama() + " (" + mahasiswa.getNim() + ")");

        String[] kolom = {"ID", "Judul", "Deadline", "Prioritas", "Status"};
        model = new DefaultTableModel(null, kolom) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;   
            }
        };
        tblTugas.setModel(model);

        tblTugas.getColumnModel().getColumn(0).setMinWidth(0);
        tblTugas.getColumnModel().getColumn(0).setMaxWidth(0);
        tblTugas.getColumnModel().getColumn(0).setWidth(0);

      
        tblTugas.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int row = tblTugas.getSelectedRow();
                if (row >= 0) {
                    selectedId = (int) model.getValueAt(row, 0);
                    txtJudul.setText((String) model.getValueAt(row, 1));
                    txtDeadline.setText((String) model.getValueAt(row, 2));
                    cmbPrioritas.setSelectedItem(model.getValueAt(row, 3));
                    cmbStatus.setSelectedItem(model.getValueAt(row, 4));
                    btnSimpan.setText("Simpan Edit");
                    btnHapus.setEnabled(true);
                }
            }
        });

        loadTugas();
    }

    private void loadTugas() {
        model.setRowCount(0);
        List<Tugas> list = TugasDAO.getByMahasiswa(mahasiswa.getNim());
        for (Tugas t : list) {
            model.addRow(new Object[]{
                t.getId(), t.getJudul(), t.getDeadline(),
                t.getPrioritas(), t.getStatus()
            });
        }
    }

    private void resetForm() {
        selectedId = -1;
        txtJudul.setText("");
        txtDeadline.setText("");
        cmbPrioritas.setSelectedIndex(0);
        cmbStatus.setSelectedIndex(0);
        btnSimpan.setText("Tambah Tugas");
        btnHapus.setEnabled(false);
        tblTugas.clearSelection();
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        jLabel1     = new javax.swing.JLabel();
        jLabel2     = new javax.swing.JLabel();
        jLabel3     = new javax.swing.JLabel();
        jLabel4     = new javax.swing.JLabel();
        jLabel5     = new javax.swing.JLabel();
        lblUser     = new javax.swing.JLabel();
        txtJudul    = new javax.swing.JTextField();
        txtDeadline = new javax.swing.JTextField();
        cmbStatus   = new javax.swing.JComboBox<>();
        cmbPrioritas= new javax.swing.JComboBox<>();
        btnSimpan   = new javax.swing.JButton();
        btnHapus    = new javax.swing.JButton();
        btnBatal    = new javax.swing.JButton();
        btnLogout   = new javax.swing.JButton();
        jScrollPane2= new javax.swing.JScrollPane();
        tblTugas    = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18));
        jLabel1.setText("MANAJEMEN TUGAS MAHASISWA");

        jLabel2.setText("Judul Tugas");
        jLabel3.setText("Deadline");
        jLabel4.setText("Prioritas");
        jLabel5.setText("Status");

        lblUser.setText("Login sebagai: -");
        lblUser.setFont(new java.awt.Font("Segoe UI", 2, 12));

        cmbStatus.setModel(new javax.swing.DefaultComboBoxModel<>(
            new String[]{"Belum Selesai", "Selesai"}));

        cmbPrioritas.setModel(new javax.swing.DefaultComboBoxModel<>(
            new String[]{"Tinggi", "Sedang", "Rendah"}));

        btnSimpan.setText("Tambah Tugas");
        btnSimpan.setBackground(new java.awt.Color(0, 120, 215));
        btnSimpan.setForeground(java.awt.Color.WHITE);
        btnSimpan.addActionListener(evt -> btnSimpanActionPerformed());

        btnHapus.setText("Hapus");
        btnHapus.setBackground(new java.awt.Color(200, 50, 50));
        btnHapus.setForeground(java.awt.Color.WHITE);
        btnHapus.setEnabled(false);
        btnHapus.addActionListener(evt -> btnHapusActionPerformed());

        btnBatal.setText("Batal / Reset");
        btnBatal.addActionListener(evt -> resetForm());

        btnLogout.setText("Logout");
        btnLogout.addActionListener(evt -> {
            dispose();
            new FormLogin().setVisible(true);
        });

        jScrollPane2.setViewportView(tblTugas);

        // -------- Layout --------
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);

        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addComponent(lblUser)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5))
                        .addGap(30, 30, 30)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtJudul, javax.swing.GroupLayout.DEFAULT_SIZE, 180, Short.MAX_VALUE)
                            .addComponent(txtDeadline)
                            .addComponent(cmbPrioritas, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cmbStatus, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnSimpan)
                        .addGap(10, 10, 10)
                        .addComponent(btnHapus)
                        .addGap(10, 10, 10)
                        .addComponent(btnBatal)
                        .addGap(50, 50, 50)
                        .addComponent(btnLogout))
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 560, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(20, Short.MAX_VALUE))
        );

        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel1)
                .addGap(4, 4, 4)
                .addComponent(lblUser)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtJudul, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtDeadline, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(cmbPrioritas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(cmbStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSimpan)
                    .addComponent(btnHapus)
                    .addComponent(btnBatal)
                    .addComponent(btnLogout))
                .addGap(20, 20, 20)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        pack();
    }

    // ============================================================
    // Event Handlers
    // ============================================================

    private void btnSimpanActionPerformed() {
        String judul    = txtJudul.getText().trim();
        String deadline = txtDeadline.getText().trim();
        String prioritas= (String) cmbPrioritas.getSelectedItem();
        String status   = (String) cmbStatus.getSelectedItem();

        if (judul.isEmpty() || deadline.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Judul dan Deadline tidak boleh kosong!", "Peringatan",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (selectedId == -1) {
            // MODE TAMBAH
            Tugas t = new Tugas(judul, deadline, prioritas, status);
            boolean ok = TugasDAO.tambah(t, mahasiswa.getNim());
            if (ok) {
                JOptionPane.showMessageDialog(this, "Tugas berhasil ditambahkan!");
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menambahkan tugas.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            // MODE EDIT
            int confirm = JOptionPane.showConfirmDialog(this,
                "Simpan perubahan tugas ini?", "Konfirmasi Edit",
                JOptionPane.YES_NO_OPTION);
            if (confirm != JOptionPane.YES_OPTION) return;

            Tugas t = new Tugas(selectedId, judul, deadline, prioritas, status);
            boolean ok = TugasDAO.update(t);
            if (ok) {
                JOptionPane.showMessageDialog(this, "Tugas berhasil diperbarui!");
            } else {
                JOptionPane.showMessageDialog(this, "Gagal memperbarui tugas.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        resetForm();
        loadTugas();
    }

    private void btnHapusActionPerformed() {
        if (selectedId == -1) return;

        int confirm = JOptionPane.showConfirmDialog(this,
            "Yakin ingin menghapus tugas ini?", "Konfirmasi Hapus",
            JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (confirm != JOptionPane.YES_OPTION) return;

        boolean ok = TugasDAO.hapus(selectedId);
        if (ok) {
            JOptionPane.showMessageDialog(this, "Tugas berhasil dihapus!");
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menghapus tugas.",
                "Error", JOptionPane.ERROR_MESSAGE);
        }

        resetForm();
        loadTugas();
    }

    // Variables declaration
    private javax.swing.JComboBox<String> cmbPrioritas;
    private javax.swing.JComboBox<String> cmbStatus;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnBatal;
    private javax.swing.JButton btnLogout;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel lblUser;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable tblTugas;
    private javax.swing.JTextField txtDeadline;
    private javax.swing.JTextField txtJudul;
}
