package servletmultiply.controller;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class multiply extends HttpServlet {
	protected void doPost(HttpServletRequest req,HttpServletResponse resp) throws ServletException, IOException {

		String a=req.getParameter("num1");
		String b=req.getParameter("num2");
		
		int ca=Integer.parseInt(a);
		int cb=Integer.parseInt(b);
		
		System.out.println(ca*cb);
		resp.getWriter().print(ca*cb);

}
}
