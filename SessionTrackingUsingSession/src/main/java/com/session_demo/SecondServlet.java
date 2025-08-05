package com.session_demo;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class SecondServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.getWriter().append("Served at: ").append(request.getContextPath());
		
		//setting the content type to text
		response.setContentType("text/html");
		
		PrintWriter out = response.getWriter();
		
		//session created in the same method using the same method that was created the session
		HttpSession session = request.getSession(false);
		
		String n = (String) session.getAttribute("uname");
		
		out.print("hello" + n);
	}

}
