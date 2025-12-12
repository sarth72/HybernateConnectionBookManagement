package sarth;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class RegistrationServlet extends HttpServlet {
	
	public void doPost (HttpServletRequest req,HttpServletResponse res) throws IOException {
		res.setContentType("text/html");
		
		String bname=req.getParameter("name");
		String author =req.getParameter("Aname");
		String genre =req.getParameter("gen");
		String price =req.getParameter("price");
		
		Book b=new Book(bname,author,genre,price);
		BookDao db= new BookDao();
		boolean status =db.saveBook(b);
		
		PrintWriter out =res.getWriter();
		if(status) {
			out.print("Database connected succfully");
			
			
		}
		else {
			out.print("Database coonection failed");
		}
		
		
		
		
	}

}
