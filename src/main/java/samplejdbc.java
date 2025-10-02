/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */


import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.sql.*;

public class samplejdbc extends HttpServlet {
    
   /* @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println("<h1>This servlet only supports POST requests.</h1>");
            out.println("<a href='http://localhost:8080/myproject/login_page.html'>Go to Login Page</a>");
        }
    }
   */
    /**
     *
     * @param request
     * @param response
     * @throws ServletException
     * @throws IOException
     */
   
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException{
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        try{
            Cookie []c=request.getCookies();
            String name=c[0].getValue();
            String pass=c[1].getValue();
          //  Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con  = DriverManager.getConnection("jdbc:mysql://localhost:3306/college", "root", "");
            if(pass.equals("Stud#123")){
            PreparedStatement ps = con.prepareStatement("select name from loginn where rollno=? ");
            ps.setString(1,name);
            ResultSet rs=ps.executeQuery();
            if(!rs.next()){
                out.println("<h1 align=center>RollNumber incorrect enter a valid one</h1>");
                out.println("<a href='http://localhost:8080/myproject/login_page.html'>continue</a>");
            }
            else{
                out.println("<center>");
                out.print("<welcome to the future><br>");
                out.print("<h1>Mr."+rs.getString("name")+"</h1>");
                out.print("</center>");
                out.print("<link rel='stylesheet' href='login_css.css'>");
                out.println("<a class='ll' href='http://localhost:8080/myproject/login_page.html'>LogOut</a>");
            }
            }
            else{
                out.println("<h1 align=center>password incorrect enter a valid one</h1>");
                out.println("<a href='http://localhost:8080/myproject/login_page.html'>continue</a>");
            }
            
        }
        catch(SQLException e){
            out.println(e.getMessage());
        }
    }
}
