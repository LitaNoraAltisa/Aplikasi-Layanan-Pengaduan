package Koneksi;

import java.sql.*;
import javax.swing.JOptionPane;

public class Koneksi {
    private static Connection conn;
    
    public static Connection KoneksiDB() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // atau "com.mysql.cj.jdbc.Driver" untuk MySQL terbaru
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/layanan", "root", "");
            System.out.println("Koneksi berhasil!");
            return conn;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Koneksi gagal: " + e);
            return null;
        }
    }
}