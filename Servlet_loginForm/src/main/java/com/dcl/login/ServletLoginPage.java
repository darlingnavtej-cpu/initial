package com.dcl.login;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

public class ServletLoginPage extends GenericServlet {

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {

		String name1 = req.getParameter("name");
		String password1 = req.getParameter("password");
		String phon = req.getParameter("phone");
		String email = req.getParameter("email");

		PrintWriter pw1 = res.getWriter();
		pw1.print("<h1> Name is  " + name1 + " </h1>");
		pw1.print("<h1> Password is  " + password1 + " </h1>");
		pw1.print("<H1>   PhoneNumber iS " + phon + " </h1>");
		pw1.print("<H1> Email  iS " + email + " </h1>");

		// load the records into the database
         
		Connection con = null;
		PreparedStatement pstmt = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/loginpage", "root", "admin");
			pstmt = con.prepareStatement("insert into  page values(?,?,?,?)");

			String name = req.getParameter("name");
			String password = req.getParameter("password");
			String phone = req.getParameter("phone");
			String email1 = req.getParameter("email");

			pstmt.setString(1, name);
			pstmt.setString(2, password);
			pstmt.setString(3, phone);
			pstmt.setString(4, email1);
		
			
		    PrintWriter pw2 = res.getWriter();

			int row = pstmt.executeUpdate();
			pw2.print(" <h1> updated :" + row + "</h1>");
			pw2.print(" <h1> your data is submitted" + " </h1>");

		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			if (con != null) {
				try {
					con.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				if (pstmt != null) {
					try {
						pstmt.close();
					} catch (SQLException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
			}
		}

	}

}
