package com.example.web;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/devops")
public class HelloServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>DevOps Information</title>");
        out.println("<style>");
        out.println("body { font-family: Arial, sans-serif; margin: 40px; background-color: #f4f4f4; }");
        out.println(".container { max-width: 1000px; margin: 0 auto; background: white; padding: 20px; border-radius: 8px; box-shadow: 0 0 10px rgba(0,0,0,0.1); }");
        out.println("h1 { color: #333; border-bottom: 2px solid #4CAF50; padding-bottom: 10px; }");
        out.println("h2 { color: #4CAF50; margin-top: 20px; }");
        out.println("ul { line-height: 1.6; }");
        out.println("li { margin-bottom: 10px; }");
        out.println(".footer { margin-top: 30px; padding-top: 10px; border-top: 1px solid #ddd; color: #666; font-size: 0.9em; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='container'>");
        out.println("<h1>Understanding DevOps</h1>");
        
        out.println("<h2>What is DevOps?</h2>");
        out.println("<p>DevOps is a set of practices that combines software development (Dev) and IT operations (Ops). " +
                   "It aims to shorten the systems development life cycle and provide continuous delivery with high software quality.</p>");
        
        out.println("<h2>Why DevOps?</h2>");
        out.println("<p>DevOps is important because it:</p>");
        out.println("<ul>");
        out.println("<li><strong>Accelerates time to market:</strong> Faster delivery of features and fixes</li>");
        out.println("<li><strong>Improves collaboration:</strong> Breaks down silos between development and operations teams</li>");
        out.println("<li><strong>Increases deployment frequency:</strong> Enables more frequent code deployments</li>");
        out.println("<li><strong>Enhances reliability:</strong> Improves mean time to recovery and reduces failure rate</li>");
        out.println("<li><strong>Provides scalability:</strong> Efficiently manages infrastructure and development processes</li>");
        out.println("</ul>");
        
        out.println("<h2>Key DevOps Practices</h2>");
        out.println("<ul>");
        out.println("<li><strong>Continuous Integration (CI):</strong> Developers regularly merge code changes into a central repository</li>");
        out.println("<li><strong>Continuous Delivery (CD):</strong> Automatically preparing code changes for production release</li>");
        out.println("<li><strong>Infrastructure as Code (IaC):</strong> Managing infrastructure through code instead of manual processes</li>");
        out.println("<li><strong>Monitoring and Logging:</strong> Tracking application performance and infrastructure health</li>");
        out.println("<li><strong>Communication and Collaboration:</strong> Increasing transparency and information sharing</li>");
        out.println("</ul>");
        
        out.println("<h2>DevOps Roles and Responsibilities</h2>");
        out.println("<ul>");
        out.println("<li><strong>Automation Engineer:</strong> Implements CI/CD pipelines and automation tools</li>");
        out.println("<li><strong>Release Manager:</strong> Coordinates and manages releases across environments</li>");
        out.println("<li><strong>Quality Assurance Engineer:</strong> Ensures software quality through automated testing</li>");
        out.println("<li><strong>Security Engineer (DevSecOps):</strong> Integrates security practices into DevOps workflows</li>");
        out.println("<li><strong>System Reliability Engineer:</strong> Maintains system stability and performance</li>");
        out.println("</ul>");
        
        out.println("<div class='footer'>");
        out.println("<p>This DevOps information application was deployed using Tomcat and Maven - demonstrating DevOps practices in action!</p>");
        out.println("<p>Current time: " + new java.util.Date() + "</p>");
        out.println("</div>");
        
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }
}