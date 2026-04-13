// Task5Crud.java

/*
 * o Write a Java program that performs the following CRUD operations:  Insert
 * a new record.  Update an existing record.  Select and display records. 
 * Delete a record from the database.
 */

// task 4 lab exercise 1

package Jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

//CrudOperation
public class Task5Crud {
    jdbc_connectionPra conn = new jdbc_connectionPra();
    Connection connection;

    public void insert() {
        connection = conn.getConnection();
        try {
            PreparedStatement pstm = connection.prepareStatement("insert into employee(name,age,email) values(?,?,?) ");
            pstm.setString(1, "Prachi");
            pstm.setInt(2, 24);
            pstm.setString(3, "prachi@gmail.com");
            int i = pstm.executeUpdate();
            if (i > 0) {
                System.out.println("Insert Sucessfully");
            }
        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

    }

    public void update() {
        connection = conn.getConnection();
        try {
            PreparedStatement pstm = connection.prepareStatement("update employee set name=?,age=?,email=? where id=?");
            pstm.setString(1, "Aman");
            pstm.setInt(2, 23);
            pstm.setString(3, "amanay@gmail.com");
            pstm.setInt(4, 1);
            int i = pstm.executeUpdate();
            if (i > 0) {
                System.out.println("Data update succesfully !!");
            }
        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

    public void delete() {
        connection = conn.getConnection();
        try {
            PreparedStatement pstm = connection.prepareStatement("delete from employee where id=?");
            pstm.setInt(1, 1);
            int i = pstm.executeUpdate();
            if (i > 0) {
                System.out.println("Delete successfully !!!");
            }
        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

    }

    public void getAllData() {
        connection = conn.getConnection();
        try {
            PreparedStatement pstm = connection.prepareStatement("select *from employee");
            ResultSet rs = pstm.executeQuery();
            while (rs.next()) {
                System.out.println(rs.getString("name") + " " + rs.getInt("id") + " " + rs.getString("email"));

            }
        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

    }

    public void getDatabyid() {
        connection = conn.getConnection();
        try {
            PreparedStatement pstm = connection.prepareStatement("select * from employee where id=?");
            pstm.setInt(1, 2);
            ResultSet rs = pstm.executeQuery();
            while (rs.next()) {
                System.out.println(rs.getString("name") + " " + rs.getInt("id") + " " + rs.getString("email"));

            }
        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

    }

    public static void main(String[] args) {
        CrudOperation q1 = new CrudOperation();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("------------crud Operation -------------");
            System.out.println("1.Insert a new record");
            System.out.println("2.Update an existing record");
            System.out.println("3.Delete records");
            System.out.println("4.display all records");
            System.out.println("5.display records by id");
            System.out.println("6.Exit");
            int choice = sc.nextInt();
            switch (choice) {
                case 1: {
                    q1.insert();
                    break;
                }
                case 2: {
                    q1.update();
                    break;
                }
                case 3: {
                    q1.delete();
                    break;
                }
                case 4: {
                    q1.getAllData();
                    break;
                }
                case 5: {
                    q1.getDatabyid();
                    break;
                }
                case 6: {
                    System.exit(0);
                }
                default:
                    throw new IllegalArgumentException("Unexpected value: " + choice);
            }

        }

    }

}
