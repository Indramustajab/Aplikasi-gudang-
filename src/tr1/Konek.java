/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tr1;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.DriverManager;

/**
 *
 * @author User
 */
public class Konek {

    public static Connection con;
    public static Statement stm;

    public static void config() {
        try {
            String url = "jdbc:mysql://127.0.0.1/db_gudangtr";
            String user = "root";
            String pass = "";
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(url, user, pass);
            stm = (Statement) con.createStatement();
            System.out.println("Koneksi Berhasil");

        } catch (Exception e) {
            System.out.println("Koneksi Gagal" + e.getMessage());

        }
    }
}
