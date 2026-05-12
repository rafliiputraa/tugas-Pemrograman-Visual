package koneksi;

import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

public class koneksi {

    private static Connection mysqlconfig;

    public static Connection configDB() {

        try {

            String url =
                    "jdbc:mysql://localhost/penjualan";

            String user = "root";

            String pass = "";

            DriverManager.registerDriver(
                    new com.mysql.cj.jdbc.Driver());

            mysqlconfig =
                    DriverManager.getConnection(
                            url,
                            user,
                            pass);

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    null,
                    "Koneksi Database Gagal : "
                    + e.getMessage());
        }

        return mysqlconfig;
    }
}