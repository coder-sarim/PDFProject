package database;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    
	public static String url="jdbc:postgresql://localhost:5432/Form_db";
	public static String name="postgres";

	public static String password="postgres";

	public static Connection getConnection() {
		
		try {
			  Class.forName("org.postgresql.Driver");

			Connection con=DriverManager.getConnection(url,name,password);
			return con;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
}
