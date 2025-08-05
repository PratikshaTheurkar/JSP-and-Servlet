package com.cookies_demo;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/SecondServlet")
public class SecondServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.getWriter().append("Served at: ").append(request.getContextPath());
		
		Cookie [] c1 = request.getCookies();
		
		PrintWriter out =response.getWriter();
		
		if(c1 !=null) {
			
			String a = c1[0].getValue();
			out.println("  "+a);
			if(a!=null) {
				out.println("  This is second servlet");
			}
			else {
				
				out.println("   Invalid request a is null");
			}
		}
		else {
			out.println("  Invalid request");

		}
	}

}
