
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// in eclips right click on project and select build path -> configure build path -> module path  -> add external path -> select jar file of  mysql-connector-java-8.0.18jar -> apply and close 
// than open module-info.java and add requires java.sql; in that fiel return  
// open xamp - start mysql -> open sqlYog -> 
public class Programe2 {

	public static void main(String[] args) {
		try {
			// Class.forName("com.mysql.cj.jdbc.Driver");
			// Connection con =
			// DriverManager.getConnection("jdbc:mysql://localhost:3307/test","root","");

			// 1. Load JDBC Driver
			// Loads the MySQL JDBC driver into memory.
			// Registers driver with DriverManager.

			Class.forName("com.mysql.cj.jdbc.Driver");

			// 2. Establish Connection
			// Connects Java application to database.
			// Returns Connection object.
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3307/test", "root", "");

			System.out.println("Connection setup");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
}

// First, the JDBC driver is loaded using Class.forName() so Java can recognize
// the database driver. Then DriverManager.getConnection() is used to establish
// a connection with the database using URL, username, and password.
