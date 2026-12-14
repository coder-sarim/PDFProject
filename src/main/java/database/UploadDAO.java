package database;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class UploadDAO {

	
	public static int savePdf(String pdfname,InputStream inputStream) {
	int flag=-1;
	try {
		Connection con=DBConnection.getConnection();
		String query="insert into documents(file_name,file_data) values(?,?)";
		PreparedStatement ps=con.prepareStatement(query);
		ps.setString(1, pdfname);
		ps.setBinaryStream(2, inputStream);
		 flag=ps.executeUpdate();
	}catch(Exception e) {
		e.getStackTrace();
	}
	return flag;
	}
	
}
