package com.student;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/AddStudentServlet")
public class AddStudentServlet extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest request,
	        HttpServletResponse response)
	        throws ServletException, IOException {

	    System.out.println("===== AddStudentServlet Started =====");

	    response.setContentType("text/html");

	    PrintWriter out = response.getWriter();

	    String name = request.getParameter("name");
	    String email = request.getParameter("email");
	    String course = request.getParameter("course");
	    int marks = Integer.parseInt(request.getParameter("marks"));

	    System.out.println(name);
	    System.out.println(email);
	    System.out.println(course);
	    System.out.println(marks);

	    try {

	        Connection con = DBConnection.getConnection();

	        System.out.println("Connection = " + con);

	        String sql = "INSERT INTO students(name,email,course,marks) VALUES(?,?,?,?)";

	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setString(1, name);
	        ps.setString(2, email);
	        ps.setString(3, course);
	        ps.setInt(4, marks);

	        int rows = ps.executeUpdate();

	        System.out.println("Rows Inserted = " + rows);

	        if(rows > 0) {
	            out.println("<h2>Student Added Successfully</h2>");
	            out.println("<a href='index.html'>Home</a>");
	        } else {
	            out.println("<h2>Failed to Add Student</h2>");
	        }

	    } catch(Exception e) {
	        e.printStackTrace();
	    }
	}
}