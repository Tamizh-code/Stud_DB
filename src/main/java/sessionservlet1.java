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

/**
 *
 * @author Tamizh
 */
public class sessionservlet1 extends HttpServlet {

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
            HttpSession s=request.getSession();
            s.setAttribute("un",name);
            s.setAttribute("de",dep);
            s.setAttribute("co",col);
            s.setAttribute("ge",gen);
            s.setAttribute("e",em);
            s.setAttribute("p",ph);
            response.sendRedirect("http://localhost:8080/myproject/reglod.html");
        }
        catch(IOException e){
            out.print("<h3 align='center'>"+e.getMessage()+"</h3>");
        }
    }

}

