package com.example.web;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/devops")
public class DevOpsOverviewServlet extends HttpServlet {
    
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
        out.println("body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; margin: 0; padding: 0; background-color: #f8f9fa; color: #333; }");
        out.println(".container { max-width: 1200px; margin: 0 auto; padding: 20px; }");
        out.println("header { background: linear-gradient(135deg, #ff6b6b 0%, #ee5a52 100%); color: white; padding: 30px 0; text-align: center; border-radius: 10px 10px 0 0; margin-bottom: 20px; }");
        out.println("h1 { margin: 0; font-size: 2.5em; }");
        out.println("h2 { color: #ff6b6b; border-bottom: 2px solid #ff6b6b; padding-bottom: 10px; margin-top: 30px; }");
        out.println(".nav { display: flex; justify-content: center; gap: 15px; margin: 20px 0; flex-wrap: wrap; }");
        out.println(".btn { padding: 12px 25px; background: #ff6b6b; color: white; text-decoration: none; border-radius: 5px; transition: all 0.3s; border: none; cursor: pointer; font-size: 1em; }");
        out.println(".btn:hover { background: #ee5a52; transform: translateY(-2px); box-shadow: 0 4px 8px rgba(0,0,0,0.2); }");
        out.println(".content-card { background: white; padding: 25px; border-radius: 8px; box-shadow: 0 4px 6px rgba(0,0,0,0.1); margin: 20px 0; }");
        out.println(".benefits-grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(250px, 1fr)); gap: 20px; margin: 30px 0; }");
        out.println(".benefit-card { background: #ffeaea; padding: 20px; border-radius: 8px; border-left: 4px solid #ff6b6b; }");
        out.println(".footer { margin-top: 40px; padding-top: 20px; border-top: 1px solid #ddd; color: #666; text-align: center; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='container'>");
        out.println("<header>");
        out.println("<h1>Understanding DevOps</h1>");
        out.println("<p>Comprehensive guide to DevOps practices, principles, and benefits</p>");
        out.println("</header>");
        
        out.println("<div class='nav'>");
        out.println("<a href='index.jsp' class='btn'>Home</a>");
        out.println("<a href='devops' class='btn active'>DevOps Overview</a>");
        out.println("<a href='tools' class='btn'>DevOps Tools</a>");
        out.println("<a href='roadmap' class='btn'>Learning Roadmap</a>");
        out.println("</div>");
        
        out.println("<div class='content-card'>");
        out.println("<h2>What is DevOps?</h2>");
        out.println("<p>DevOps is a cultural and professional movement that stresses communication, collaboration, integration, and automation between software developers and IT operations professionals. It aims to help organizations rapidly produce software products and services and improve operations performance.</p>");
        out.println("</div>");
        
        out.println("<h2>Why DevOps Matters</h2>");
        out.println("<div class='benefits-grid'>");
        out.println("<div class='benefit-card'>");
        out.println("<h3>🚀 Faster Delivery</h3>");
        out.println("<p>Accelerate time to market through streamlined development and deployment processes</p>");
        out.println("</div>");
        out.println("<div class='benefit-card'>");
        out.println("<h3>🔄 Improved Collaboration</h3>");
        out.println("<p>Break down silos between development and operations teams</p>");
        out.println("</div>");
        out.println("<div class='benefit-card'>");
        out.println("<h3>⚡ Increased Efficiency</h3>");
        out.println("<p>Automate repetitive tasks and optimize workflows</p>");
        out.println("</div>");
        out.println("<div class='benefit-card'>");
        out.println("<h3>🔒 Enhanced Reliability</h3>");
        out.println("<p>Improve system stability and reduce failure rates</p>");
        out.println("</div>");
        out.println("</div>");
        
        out.println("<div class='content-card'>");
        out.println("<h2>Key DevOps Practices</h2>");
        out.println("<ul>");
        out.println("<li><strong>Continuous Integration (CI):</strong> Developers regularly merge code changes into a central repository</li>");
        out.println("<li><strong>Continuous Delivery (CD):</strong> Automatically preparing code changes for production release</li>");
        out.println("<li><strong>Infrastructure as Code (IaC):</strong> Managing infrastructure through code instead of manual processes</li>");
        out.println("<li><strong>Monitoring and Logging:</strong> Tracking application performance and infrastructure health</li>");
        out.println("<li><strong>Communication and Collaboration:</strong> Increasing transparency and information sharing</li>");
        out.println("</ul>");
        out.println("</div>");
        
        out.println("<div class='content-card'>");
        out.println("<h2>DevOps Roles and Responsibilities</h2>");
        out.println("<ul>");
        out.println("<li><strong>Automation Engineer:</strong> Implements CI/CD pipelines and automation tools</li>");
        out.println("<li><strong>Release Manager:</strong> Coordinates and manages releases across environments</li>");
        out.println("<li><strong>Quality Assurance Engineer:</strong> Ensures software quality through automated testing</li>");
        out.println("<li><strong>Security Engineer (DevSecOps):</strong> Integrates security practices into DevOps workflows</li>");
        out.println("<li><strong>System Reliability Engineer:</strong> Maintains system stability and performance</li>");
        out.println("</ul>");
        out.println("</div>");
        
        out.println("<div class='footer'>");
        out.println("<p>DevOps Information Portal | Comprehensive guide to DevOps practices and principles</p>");
        out.println("<p>Current time: " + new java.util.Date() + "</p>");
        out.println("</div>");
        
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }
}