/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 *
 * @author Tamizh
 */
public class regServlet1 extends HttpServlet {

 @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException,ServletException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        try{
            
        String name = request.getParameter("uname").replace(" ", "_");
        String dep = request.getParameter("dept").replace(" ", "_");
        String col = request.getParameter("coll").replace(" ", "_");
        String gen = request.getParameter("gend").replace(" ", "_");
        String em = request.getParameter("mail").replace(" ", "_");
        String ph = request.getParameter("num").replace(" ", "_");
            Cookie c1=new Cookie("n",name);
            Cookie c2=new Cookie("d",dep);
            Cookie c3=new Cookie("c",col);
            Cookie c4=new Cookie("g",gen);
            Cookie c5=new Cookie("e",em);
            Cookie c6=new Cookie("p",ph);
            response.addCookie(c1);
            response.addCookie(c2);
            response.addCookie(c3);
            response.addCookie(c4);
            response.addCookie(c5);
            response.addCookie(c6);
            response.sendRedirect("http://localhost:8080/myproject/reglod.html");
        }
        catch(IOException e){
            out.print("<h3 align='center'>"+e.getMessage()+"</h3>");
        }
    }

}

