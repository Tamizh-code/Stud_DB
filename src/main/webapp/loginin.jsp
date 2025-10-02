

<%@page import="java.net.URLEncoder"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%@page language="java" import="java.io.*,java.sql.*,jakarta.servlet.http.*,jakarta.servlet.*" %>
<% String  rol=request.getParameter("uname");
   String  pas=request.getParameter("pass");
   try{
     Class.forName("com.mysql.cj.jdbc.Driver");
     Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/college", "root", "");
     if(pas.equals("Stud#123")){
     PreparedStatement ps=con.prepareStatement("Select name from loginn where rollno=?");
     ps.setString(1,rol);
     ResultSet rs=ps.executeQuery();
     boolean r=rs.next();
     if(r){
        String name=rs.getString("name");
        String nnn=URLEncoder.encode(name,"UTF-8");
        Cookie c1=new Cookie("nam",nnn);
        response.addCookie(c1);
        response.sendRedirect("http://localhost:8080/myproject/logout.jsp");
    }
    else{
       out.print("incorrect rollnumber");
      response.sendRedirect("http://localhost:8080/myproject/login_page.html");
    }
    }
    else{
      out.print("password incorrect");
      response.sendRedirect("http://localhost:8080/myproject/login_page.html");
    }
     
    }
    catch(Exception e){
       out.println(e.getMessage());
    } 
%> 
