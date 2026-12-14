package servlet;

import java.io.IOException;
import java.io.InputStream;

import database.UploadDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

@MultipartConfig
public class UploadPDF extends HttpServlet {
 @Override
protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	// TODO Auto-generated method stub
	//super.doPost(req, resp);
	 
	 Part filepart=req.getPart("pdf");
		InputStream inputStream=filepart.getInputStream();
        String filename = filepart.getSubmittedFileName();
		 
		int x= UploadDAO.savePdf(filename,inputStream);
		if (x==1) {
			 resp.getWriter().println( "PDF uploaded successfully: " + filename  );
		}
		else {
			 resp.getWriter().println( "PDF upload fail: " + filename  );
		}
		 

	
}
}
