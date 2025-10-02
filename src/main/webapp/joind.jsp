

<%@page import="java.net.URLDecoder"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<html>
    <head>
        <title>Join.we</title>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <link rel="icon" href="images/elearn.png"> 
       
    </head>
    <body>
    <center>
        <%
            Cookie []c=request.getCookies();
           String rolln=URLDecoder.decode(c[1].getValue(),"UTF-8");
           String namee=URLDecoder.decode(c[2].getValue(),"UTF-8");
            
               if (c != null) {
            for (Cookie cookie : c) {
                cookie.setMaxAge(0);
                response.addCookie(cookie); 
            }
        }
        else{
            out.print("no data");
            }
           %>
           <fieldset>
                <h1><i>Joined in learning world</i></h1>
           <h1><i><%="Mr."+rolln %></i></h1>
           <h1><i><%="Mr."+namee %></i></h1>
           </fieldset>
          
    </center>
        
           <button><a href="http://localhost:8080/myproject/login_page.html">Login</a></button>
           
    </body>
    <style>
        fieldset{
            background-color: beige;
            margin: 10% 10%;
        }
        body{
            margin-top: 15%;
            align-items: center;
            background-color: navy;
            
        }
        button{
            margin-top: 5px;
            border-radius: 10px;
            margin-left: 60%;
            padding: 1%;
        }
        a{
    text-decoration: none;
    color: navy;
}
    </style>
</html>
