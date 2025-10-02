

<%@page import="java.net.URLEncoder"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%@page language="java" import="java.io.*,java.sql.*,jakarta.servlet.http.*,jakarta.servlet.*" %>
<% String  rol=request.getParameter("uname");
   String  nam=request.getParameter("nnn");
   try{
     Class.forName("com.mysql.cj.jdbc.Driver");
     Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/college", "root", "");
     PreparedStatement ps=con.prepareStatement("insert into loginn(rollno,name) values(?,?)");
     ps.setString(1,rol);
     ps.setString(2,nam);
     int rs=ps.executeUpdate();
     if(rs>0){
      String aaa=URLEncoder.encode(nam,"UTF-8");
      String bbb=URLEncoder.encode(rol,"UTF-8");
        Cookie c1=new Cookie("ccc",bbb);
        Cookie c2=new Cookie("ddd", aaa);
        response.addCookie(c1);
        response.addCookie(c2);
        response.sendRedirect("http://localhost:8080/myproject/joind.jsp");
    }
    else{
     out.print("<h1>some error in entering value</h1><br>");
     out.print("<a href='http://localhost:8080/myproject/join1.html'>ReJoin</a>");
    }
     
     
    }
    catch(Exception e){
       out.println(e.getMessage());
    } 
%> 
<style>
    a{
    text-decoration: none;
    color: beige;
    font-size: 200%;
    padding: 1%;
    margin: 7%;
    border-radius: 15%;
    background-color: brown;
}
</style>
