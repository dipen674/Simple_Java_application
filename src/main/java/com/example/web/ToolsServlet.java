package com.example.web;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/tools")
public class ToolsServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>DevOps Tools</title>");
        out.println("<style>");
        out.println("body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; margin: 0; padding: 0; background-color: #f8f9fa; color: #333; }");
        out.println(".container { max-width: 1200px; margin: 0 auto; padding: 20px; }");
        out.println("header { background: linear-gradient(135deg, #2196F3 0%, #1976D2 100%); color: white; padding: 30px 0; text-align: center; border-radius: 10px 10px 0 0; margin-bottom: 20px; }");
        out.println("h1 { margin: 0; font-size: 2.5em; }");
        out.println("h2 { color: #2196F3; border-bottom: 2px solid #2196F3; padding-bottom: 10px; margin-top: 30px; }");
        out.println(".nav { display: flex; justify-content: center; gap: 15px; margin: 20px 0; flex-wrap: wrap; }");
        out.println(".btn { padding: 12px 25px; background: #2196F3; color: white; text-decoration: none; border-radius: 5px; transition: all 0.3s; border: none; cursor: pointer; font-size: 1em; }");
        out.println(".btn:hover { background: #1976D2; transform: translateY(-2px); box-shadow: 0 4px 8px rgba(0,0,0,0.2); }");
        out.println(".tools-container { display: grid; grid-template-columns: repeat(auto-fit, minmax(300px, 1fr)); gap: 20px; margin: 30px 0; }");
        out.println(".tool-card { background: white; padding: 20px; border-radius: 8px; box-shadow: 0 4px 6px rgba(0,0,0,0.1); transition: transform 0.3s; }");
        out.println(".tool-card:hover { transform: translateY(-5px); box-shadow: 0 8px 15px rgba(0,0,0,0.2); }");
        out.println(".tool-card h3 { color: #2196F3; margin-top: 0; }");
        out.println(".category { background: #e3f2fd; padding: 15px; border-left: 4px solid #2196F3; margin: 15px 0; border-radius: 4px; }");
        out.println(".footer { margin-top: 40px; padding-top: 20px; border-top: 1px solid #ddd; color: #666; text-align: center; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='container'>");
        out.println("<header>");
        out.println("<h1>Essential DevOps Tools</h1>");
        out.println("<p>Comprehensive guide to tools that power modern DevOps practices</p>");
        out.println("</header>");
        
        out.println("<div class='nav'>");
        out.println("<a href='index.jsp' class='btn'>Home</a>");
        out.println("<a href='devops' class='btn'>DevOps Overview</a>");
        out.println("<a href='tools' class='btn active'>DevOps Tools</a>");
        out.println("<a href='roadmap' class='btn'>Learning Roadmap</a>");
        out.println("</div>");
        
        out.println("<h2>DevOps Toolchain Categories</h2>");
        
        out.println("<div class='tools-container'>");
        
        // CI/CD Tools
        out.println("<div class='tool-card'>");
        out.println("<h3>CI/CD & Automation</h3>");
        out.println("<div class='category'>");
        out.println("<h4>Continuous Integration</h4>");
        out.println("<ul>");
        out.println("<li><strong>Jenkins:</strong> Extensible automation server</li>");
        out.println("<li><strong>GitLab CI:</strong> Integrated CI/CD solution</li>");
        out.println("<li><strong>GitHub Actions:</strong> GitHub-native automation</li>");
        out.println("<li><strong>CircleCI:</strong> Cloud-based CI/CD</li>");
        out.println("</ul>");
        out.println("</div>");
        out.println("</div>");
        
        // Containerization Tools
        out.println("<div class='tool-card'>");
        out.println("<h3>Containerization</h3>");
        out.println("<div class='category'>");
        out.println("<h4>Container Platforms</h4>");
        out.println("<ul>");
        out.println("<li><strong>Docker:</strong> Container runtime and platform</li>");
        out.println("<li><strong>Kubernetes:</strong> Container orchestration</li>");
        out.println("<li><strong>OpenShift:</strong> Enterprise Kubernetes platform</li>");
        out.println("<li><strong>Podman:</strong> Docker alternative</li>");
        out.println("</ul>");
        out.println("</div>");
        out.println("</div>");
        
        // Infrastructure as Code
        out.println("<div class='tool-card'>");
        out.println("<h3>Infrastructure as Code</h3>");
        out.println("<div class='category'>");
        out.println("<h4>IaC Tools</h4>");
        out.println("<ul>");
        out.println("<li><strong>Terraform:</strong> Cloud infrastructure provisioning</li>");
        out.println("<li><strong>Ansible:</strong> Configuration management</li>");
        out.println("<li><strong>Chef/Puppet:</strong> Configuration management</li>");
        out.println("<li><strong>CloudFormation:</strong> AWS-specific IaC</li>");
        out.println("</ul>");
        out.println("</div>");
        out.println("</div>");
        
        // Monitoring & Logging
        out.println("<div class='tool-card'>");
        out.println("<h3>Monitoring & Logging</h3>");
        out.println("<div class='category'>");
        out.println("<h4>Observability Tools</h4>");
        out.println("<ul>");
        out.println("<li><strong>Prometheus:</strong> Metrics collection</li>");
        out.println("<li><strong>Grafana:</strong> Data visualization</li>");
        out.println("<li><strong>ELK Stack:</strong> Log management</li>");
        out.println("<li><strong>Datadog:</strong> Cloud monitoring</li>");
        out.println("</ul>");
        out.println("</div>");
        out.println("</div>");
        
        out.println("</div>"); // Close tools-container
        
        out.println("<h2>Tool Selection Guide</h2>");
        out.println("<div class='category'>");
        out.println("<ul>");
        out.println("<li><strong>Start small:</strong> Begin with essential tools like Git, Docker, and Jenkins</li>");
        out.println("<li><strong>Consider cloud services:</strong> AWS CodePipeline, Azure DevOps, Google Cloud Build</li>");
        out.println("<li><strong>Evaluate team skills:</strong> Choose tools that match your team's expertise</li>");
        out.println("<li><strong>Community support:</strong> Prefer tools with active communities and good documentation</li>");
        out.println("</ul>");
        out.println("</div>");
        
        out.println("<div class='footer'>");
        out.println("<p>DevOps Tools Guide | Comprehensive overview of essential DevOps tools</p>");
        out.println("</div>");
        
        out.println("</div>"); // Close container
        out.println("</body>");
        out.println("</html>");
    }
}