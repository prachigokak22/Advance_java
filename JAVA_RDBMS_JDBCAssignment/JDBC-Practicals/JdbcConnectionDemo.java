
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


// in eclips right click on project and select build path -> configure build path -> module path  -> add external path -> select jar file of  mysql-connector-java-8.0.18jar -> apply and close 

// than open module-info.java and add requires java.sql; in that fiel return  
// open xamp - start mysql -> open sqlYog -> 

public class JdbcConnectionDemo{
   public static void main(String[] args) {
		try {
            //Class.forName("com.mysql.cj.jdbc.Driver");
			//Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3307/test","root","");
			
            Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3307/test","root","");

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

