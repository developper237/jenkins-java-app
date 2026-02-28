package com.example;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/hello")
public class HelloServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Jenkins CI/CD Demo</title>");
        out.println("<style>");
        out.println("body { font-family: Arial, sans-serif; margin: 50px; background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); }");
        out.println(".container { background: white; padding: 40px; border-radius: 10px; box-shadow: 0 10px 40px rgba(0,0,0,0.1); }");
        out.println("h1 { color: #667eea; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='container'>");
        out.println("<h1>🎉 Bienvenue dans l'application Java avec Jenkins CI/CD!</h1>");
        out.println("<p>Cette application a été déployée automatiquement via Jenkins.</p>");
        out.println("<p><strong>Version:</strong> 1.0-SNAPSHOT</p>");
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }
}
