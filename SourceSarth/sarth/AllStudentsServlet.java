package sarth;

import java.io.IOException;
import java.util.ArrayList;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class AllStudentsServlet extends HttpServlet{
	public void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException, IOException {
		
		
		ArrayList<Book> list=null;
		
		BookDao db=new BookDao();
		list=db.getAllBook();
		
		req.setAttribute("Booklist", list);
		
		RequestDispatcher rd=req.getRequestDispatcher("viewAllStudent.jsp");
		rd.forward(req, res);
		
	}

}
