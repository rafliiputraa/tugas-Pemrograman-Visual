package tampilan;

import koneksi.koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class Pelanggan extends javax.swing.JFrame {

    javax.swing.JTextField txtid;
    javax.swing.JTextField txtnm;
    javax.swing.JTextField txttelp;

    javax.swing.JTextArea txtalamat;

    javax.swing.JRadioButton rlaki;
    javax.swing.JRadioButton rperempuan;

    javax.swing.JButton bsimpan;

    javax.swing.JTable tblplgn;

    public Pelanggan() {

        initComponents();
        datatable();
    }

    private void datatable() {

        DefaultTableModel tbl =
                new DefaultTableModel();

        tbl.addColumn("ID");
        tbl.addColumn("Nama");
        tbl.addColumn("JK");
        tbl.addColumn("Telepon");
        tbl.addColumn("Alamat");

        tblplgn.setModel(tbl);

        try {

            Connection conn =
                    koneksi.configDB();

            String sql =
                    "SELECT * FROM pelanggan";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                tbl.addRow(new Object[]{

                    rs.getString(1),
                    rs.getString(2),
                    rs.getString(3),
                    rs.getString(4),
                    rs.getString(5)

                });
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage());
        }
    }

    private void initComponents() {

        txtid = new javax.swing.JTextField();

        txtnm = new javax.swing.JTextField();

        txttelp = new javax.swing.JTextField();

        txtalamat = new javax.swing.JTextArea();

        rlaki = new javax.swing.JRadioButton();

        rperempuan =
                new javax.swing.JRadioButton();

        bsimpan = new javax.swing.JButton();

        tblplgn = new javax.swing.JTable();

        setDefaultCloseOperation(
                javax.swing.WindowConstants.EXIT_ON_CLOSE);

        rlaki.setText("Laki-Laki");

        rperempuan.setText("Perempuan");

        bsimpan.setText("Simpan");

        bsimpan.addActionListener(
                new java.awt.event.ActionListener() {

            public void actionPerformed(
                    java.awt.event.ActionEvent evt) {

                bsimpanActionPerformed(evt);
            }
        });

        txtalamat.setColumns(20);

        txtalamat.setRows(5);

        javax.swing.JScrollPane area =
                new javax.swing.JScrollPane(
                        txtalamat);

        javax.swing.JScrollPane table =
                new javax.swing.JScrollPane(
                        tblplgn);

        javax.swing.GroupLayout layout =
                new javax.swing.GroupLayout(
                        getContentPane());

        getContentPane().setLayout(layout);

        layout.setHorizontalGroup(

                layout.createParallelGroup(
                        javax.swing.GroupLayout.Alignment.LEADING)

                        .addGroup(layout.createSequentialGroup()

                                .addGap(20,20,20)

                                .addGroup(layout.createParallelGroup(
                                        javax.swing.GroupLayout.Alignment.LEADING)

                                        .addComponent(txtid)

                                        .addComponent(txtnm)

                                        .addComponent(txttelp)

                                        .addComponent(area)

                                        .addComponent(table)

                                        .addGroup(layout.createSequentialGroup()

                                                .addComponent(rlaki)

                                                .addGap(20,20,20)

                                                .addComponent(rperempuan))

                                        .addComponent(bsimpan))

                                .addGap(20,20,20))
        );

        layout.setVerticalGroup(

                layout.createParallelGroup(
                        javax.swing.GroupLayout.Alignment.LEADING)

                        .addGroup(layout.createSequentialGroup()

                                .addGap(20,20,20)

                                .addComponent(txtid,
                                        javax.swing.GroupLayout.PREFERRED_SIZE,
                                        30,
                                        javax.swing.GroupLayout.PREFERRED_SIZE)

                                .addGap(10,10,10)

                                .addComponent(txtnm,
                                        javax.swing.GroupLayout.PREFERRED_SIZE,
                                        30,
                                        javax.swing.GroupLayout.PREFERRED_SIZE)

                                .addGap(10,10,10)

                                .addGroup(layout.createParallelGroup(
                                        javax.swing.GroupLayout.Alignment.BASELINE)

                                        .addComponent(rlaki)

                                        .addComponent(rperempuan))

                                .addGap(10,10,10)

                                .addComponent(txttelp,
                                        javax.swing.GroupLayout.PREFERRED_SIZE,
                                        30,
                                        javax.swing.GroupLayout.PREFERRED_SIZE)

                                .addGap(10,10,10)

                                .addComponent(area,
                                        javax.swing.GroupLayout.PREFERRED_SIZE,
                                        80,
                                        javax.swing.GroupLayout.PREFERRED_SIZE)

                                .addGap(10,10,10)

                                .addComponent(bsimpan)

                                .addGap(20,20,20)

                                .addComponent(table,
                                        javax.swing.GroupLayout.PREFERRED_SIZE,
                                        200,
                                        javax.swing.GroupLayout.PREFERRED_SIZE)

                                .addGap(20,20,20))
        );

        pack();

        setLocationRelativeTo(null);
    }

    private void bsimpanActionPerformed(
            java.awt.event.ActionEvent evt) {

        String jk = "";

        if (rlaki.isSelected()) {

            jk = "Laki-Laki";

        } else {

            jk = "Perempuan";
        }

        try {

            Connection conn =
                    koneksi.configDB();

            String sql =
                    "INSERT INTO pelanggan VALUES (?,?,?,?,?)";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1,
                    txtid.getText());

            ps.setString(2,
                    txtnm.getText());

            ps.setString(3,
                    jk);

            ps.setString(4,
                    txttelp.getText());

            ps.setString(5,
                    txtalamat.getText());

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    null,
                    "Data Berhasil Disimpan");

            datatable();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage());
        }
    }

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(
                new Runnable() {

            public void run() {

                new Pelanggan().setVisible(true);
            }
        });
    }
}