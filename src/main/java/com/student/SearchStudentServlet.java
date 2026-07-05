package com.student;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/SearchStudentServlet")
public class SearchStudentServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        int id = Integer.parseInt(request.getParameter("id"));
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM students WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
            out.println("<title>Search Student</title>");
            out.println("<link rel='stylesheet' href='css/v.css'>");
            out.println("</head>");
            out.println("<body>");
            if (rs.next()) {
                out.println("<div class='table-container'>");
                out.println("<h2>Student Details</h2>");
                out.println("<table class='student-table'>");
                out.println("<tr><th>ID</th><th>Name</th><th>Email</th><th>Course</th><th>Marks</th></tr>");
                out.println("<tr>");
                out.println("<td>" + rs.getInt(1) + "</td>");
                out.println("<td>" + rs.getString(2) + "</td>");
                out.println("<td>" + rs.getString(3) + "</td>");
                out.println("<td>" + rs.getString(4) + "</td>");
                out.println("<td>" + rs.getInt(5) + "</td>");
                out.println("</tr>");
                out.println("</table>");
                out.println("<br><a href='index.html' class='back-link'>← Back to Dashboard</a>");
                out.println("</div>");
            } else {
                out.println("<div class='container message-page'>");
                out.println("<div class='alert alert-error'>Student Not Found</div>");
                out.println("<a href='index.html' class='back-link'>← Back to Dashboard</a>");
                out.println("</div>");
            }
            out.println("</body></html>");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
