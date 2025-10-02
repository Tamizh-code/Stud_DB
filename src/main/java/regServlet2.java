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
public class regServlet2 extends HttpServlet {

     @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException{
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        try{
            Cookie []cookies=request.getCookies();
            if (cookies != null) {
            String name = "";
            String dep = "";
            String col = "";
            String gen = "";
            String em = "";
            String ph = "";
            for (Cookie cookie : cookies) {
                switch (cookie.getName()) {
                    case "n":
                        name = cookie.getValue();
                        break;
                    case "d":
                        dep = cookie.getValue();
                        break;
                    case "c":
                        col = cookie.getValue();
                        break;
                    case "g":
                        gen = cookie.getValue();
                        break;
                    case "e":
                        em = cookie.getValue();
                        break;
                    case "p":
                        ph = cookie.getValue();
                        break;
                }
            }

            // Display cookie values
            out.print("<div align='center' style='background-color: rgb(0, 4, 39); color: aliceblue;'><br><br><br>");
            out.print("<img src='images/check.gif' alt='GIF' width='5%' style='border-radius: 50% margin-top: 5%;'><br><br>");
            out.print("<h2>Registered Successfully</h2>");
            out.print("<h2>Your Name is: " + name + "</h2>");
            out.print("<h2>Your Department is: " + dep + "</h2>");
            out.print("<h2>Your College is: " + col + "</h2>");
            out.print("<h2>Your Gender is: " + gen + "</h2>");
            out.print("<h2>Your Email ID is: " + em + "</h2>");
            out.print("<h2>Your Phone Number is: " + ph + "</h2><br>");
            out.print("<a href='http://localhost:8080/myproject/reghtml.html' style='color: rgb(0, 0, 0); background-color: rgb(255, 255, 255);'>Done</a><br><br>");
            out.print("<style>a {margin-left: 70%; padding: 10px 10px; border-radius: 20px; font-size: large; margin-bottom: 50px;} a:hover {color: aliceblue; background-color: black; box-shadow: 5px 5px 5px black;} </style>");
            out.print("</div>");
        } else {
            out.print("<h3>No cookies found!</h3>");
        }
    } catch (Exception e) {
        out.print("<h3 align='center'>Something went wrong! Please try again.</h3>");
    }
}
}