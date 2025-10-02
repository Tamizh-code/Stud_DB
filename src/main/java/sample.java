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
public class sample extends HttpServlet {

    /**
     *
     * @param request
     * @param response
     * @throws IOException
     * @throws ServletException
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException,ServletException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println();
            String name=request.getParameter("uname");
            String passw=request.getParameter("pass");
            Cookie c1=new Cookie("n",name);
            Cookie c2=new Cookie("p",passw);
            response.addCookie(c1);
            response.addCookie(c2);
            out.print("<form action=\"http://localhost:8080/myproject/samplejdbc\" method=\"Post\">");
            out.print("<input type=\"submit\" value=\"continue\" class=\"in\"><br> ");
            out.print("</form>");
            //out.println("<a href='http://localhost:8080/myproject/samplejdbc'>continue</a>");
            //response.sendRedirect("http://localhost:8080/myproject/samplejdbc");
        }
    }

}