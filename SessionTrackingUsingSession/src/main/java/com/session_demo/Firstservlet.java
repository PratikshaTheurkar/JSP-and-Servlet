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

public class Firstservlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		//setting the content type to text
		response.setContentType("text/html");
		
		PrintWriter out = response.getWriter();
		String name = request.getParameter("userName");
		out.println("Welcome "+ name);//printing the user name
		
		//creating a new session 
		HttpSession session = request.getSession();
		session.setAttribute("uname", name);
		
		out.print("<a href='servlet2>visit</a>");
	}

}
