package Jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

//CrudOperation
public class CrudOperationParam {
	jdbc_connectionPra conn = new jdbc_connectionPra();
	Connection connection;

	public void insert(String name, int age, String email) {
		connection = conn.getConnection();
		try {
			PreparedStatement pstm = connection.prepareStatement("insert into employee(name,age,email) values(?,?,?) ");
			pstm.setString(1, name);
			pstm.setInt(2, age);
			pstm.setString(3, email);
			int i = pstm.executeUpdate();
			if (i > 0) {
				System.out.println("Insert Sucessfully");
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	public void update(String name, int age, String email, int id) {
		connection = conn.getConnection();
		try {
			PreparedStatement pstm = connection.prepareStatement("update employee set name=?,age=?,email=? where id=?");
			pstm.setString(1, name);
			pstm.setInt(2, age);
			pstm.setString(3, email);
			pstm.setInt(4, id);
			int i = pstm.executeUpdate();
			if (i > 0) {
				System.out.println("Data update succesfully !!");
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public void delete(int id) {
		connection = conn.getConnection();
		try {
			PreparedStatement pstm = connection.prepareStatement("delete from employee where id=?");
			pstm.setInt(1, id);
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

	public void getDatabyid(int id) {
		connection = conn.getConnection();
		try {
			PreparedStatement pstm = connection.prepareStatement("select * from employee where id=?");
			pstm.setInt(1, id);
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
			System.out.println("1.Add data");
			System.out.println("2.Update Data");
			System.out.println("3.Delete Data");
			System.out.println("4.Get all Data");
			System.out.println("5.Get row data by id");
			System.out.println("6.Exit");
			int choice = sc.nextInt();
			switch (choice) {
				case 1: {
					System.out.println("enter name");
					String name = sc.next();
					System.out.println("Enter age");
					int age = sc.nextInt();
					System.out.println("Enter email");
					String email = sc.next();
					q1.insert(name, age, email);
					break;
				}
				case 2: {
					System.out.println("Enter name");
					String name = sc.next();
					System.out.println("Enter age");
					int age = sc.nextInt();
					System.out.println("Enter email");
					String email = sc.next();
					System.out.println("Enter id ");
					int id = sc.nextInt();
					q1.update(name, age, email, id);
					break;
				}
				case 3: {
					System.out.println("Enter id ");
					int id = sc.nextInt();
					q1.delete(id);
					break;
				}
				case 4: {
					q1.getAllData();
					break;
				}
				case 5: {
					System.out.println("enter id ");
					int id = sc.nextInt();
					q1.getDatabyid(id);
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
