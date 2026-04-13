// Identify which driver your Java program uses to connect to MySQL

package Jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Task2Pro1 {

    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3307/test", "root", "");

            System.out.println("Connection setup");
            System.out.println("Driver Name :" + con.getMetaData().getDriverName());
            System.out.println("Driver version :" + con.getMetaData().getDriverVersion());
        } catch (ClassNotFoundException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

    }
}
