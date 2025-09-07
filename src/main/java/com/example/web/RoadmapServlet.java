package com.example.web;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/roadmap")
public class RoadmapServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>DevOps Roadmap</title>");
        out.println("<style>");
        out.println("body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; margin: 0; padding: 0; background-color: #f8f9fa; color: #333; }");
        out.println(".container { max-width: 1200px; margin: 0 auto; padding: 20px; }");
        out.println("header { background: linear-gradient(135deg, #4CAF50 0%, #45a049 100%); color: white; padding: 30px 0; text-align: center; border-radius: 10px 10px 0 0; margin-bottom: 20px; }");
        out.println("h1 { margin: 0; font-size: 2.5em; }");
        out.println("h2 { color: #4CAF50; border-bottom: 2px solid #4CAF50; padding-bottom: 10px; margin-top: 30px; }");
        out.println(".nav { display: flex; justify-content: center; gap: 15px; margin: 20px 0; flex-wrap: wrap; }");
        out.println(".btn { padding: 12px 25px; background: #4CAF50; color: white; text-decoration: none; border-radius: 5px; transition: all 0.3s; border: none; cursor: pointer; font-size: 1em; }");
        out.println(".btn:hover { background: #367c39; transform: translateY(-2px); box-shadow: 0 4px 8px rgba(0,0,0,0.2); }");
        out.println(".roadmap-container { display: grid; grid-template-columns: repeat(auto-fit, minmax(300px, 1fr)); gap: 20px; margin: 30px 0; }");
        out.println(".roadmap-card { background: white; padding: 20px; border-radius: 8px; box-shadow: 0 4px 6px rgba(0,0,0,0.1); transition: transform 0.3s; }");
        out.println(".roadmap-card:hover { transform: translateY(-5px); box-shadow: 0 8px 15px rgba(0,0,0,0.2); }");
        out.println(".roadmap-card h3 { color: #4CAF50; margin-top: 0; }");
        out.println(".phase { background: #e8f5e9; padding: 15px; border-left: 4px solid #4CAF50; margin: 15px 0; border-radius: 4px; }");
        out.println(".footer { margin-top: 40px; padding-top: 20px; border-top: 1px solid #ddd; color: #666; text-align: center; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='container'>");
        out.println("<header>");
        out.println("<h1>DevOps Learning Roadmap</h1>");
        out.println("<p>Your guided path to becoming a DevOps professional</p>");
        out.println("</header>");
        
        out.println("<div class='nav'>");
        out.println("<a href='index.jsp' class='btn'>Home</a>");
        out.println("<a href='devops' class='btn'>DevOps Overview</a>");
        out.println("<a href='tools' class='btn'>DevOps Tools</a>");
        out.println("<a href='roadmap' class='btn active'>Learning Roadmap</a>");
        out.println("</div>");
        
        out.println("<h2>Complete DevOps Learning Path</h2>");
        
        out.println("<div class='roadmap-container'>");
        
        // Phase 1
        out.println("<div class='roadmap-card'>");
        out.println("<h3>Phase 1: Foundation</h3>");
        out.println("<div class='phase'>");
        out.println("<h4>Programming & Scripting</h4>");
        out.println("<ul>");
        out.println("<li>Python/Bash scripting</li>");
        out.println("<li>Basic programming concepts</li>");
        out.println("<li>Version Control with Git</li>");
        out.println("</ul>");
        out.println("</div>");
        out.println("<div class='phase'>");
        out.println("<h4>Linux Fundamentals</h4>");
        out.println("<ul>");
        out.println("<li>Linux command line</li>");
        out.println("<li>File system management</li>");
        out.println("<li>Process management</li>");
        out.println("</ul>");
        out.println("</div>");
        out.println("</div>");
        
        // Phase 2
        out.println("<div class='roadmap-card'>");
        out.println("<h3>Phase 2: Core DevOps</h3>");
        out.println("<div class='phase'>");
        out.println("<h4>CI/CD Pipelines</h4>");
        out.println("<ul>");
        out.println("<li>Jenkins/GitLab CI</li>");
        out.println("<li>GitHub Actions</li>");
        out.println("<li>Automated testing</li>");
        out.println("</ul>");
        out.println("</div>");
        out.println("<div class='phase'>");
        out.println("<h4>Containerization</h4>");
        out.println("<ul>");
        out.println("<li>Docker fundamentals</li>");
        out.println("<li>Container orchestration</li>");
        out.println("<li>Kubernetes basics</li>");
        out.println("</ul>");
        out.println("</div>");
        out.println("</div>");
        
        // Phase 3
        out.println("<div class='roadmap-card'>");
        out.println("<h3>Phase 3: Advanced Topics</h3>");
        out.println("<div class='phase'>");
        out.println("<h4>Cloud Platforms</h4>");
        out.println("<ul>");
        out.println("<li>AWS/Azure/GCP fundamentals</li>");
        out.println("<li>Infrastructure as Code (Terraform)</li>");
        out.println("<li>Cloud networking</li>");
        out.println("</ul>");
        out.println("</div>");
        out.println("<div class='phase'>");
        out.println("<h4>Monitoring & Logging</h4>");
        out.println("<ul>");
        out.println("<li>Prometheus & Grafana</li>");
        out.println("<li>ELK Stack</li>");
        out.println("<li>Alerting systems</li>");
        out.println("</ul>");
        out.println("</div>");
        out.println("</div>");
        
        out.println("</div>"); // Close roadmap-container
        
        out.println("<h2>Learning Resources</h2>");
        out.println("<div class='phase'>");
        out.println("<ul>");
        out.println("<li><strong>Online Courses:</strong> Udemy, Coursera, Linux Academy</li>");
        out.println("<li><strong>Certifications:</strong> AWS DevOps, Docker Certified, CKAD</li>");
        out.println("<li><strong>Books:</strong> The Phoenix Project, The DevOps Handbook</li>");
        out.println("<li><strong>Practice:</strong> Home labs, Open source contributions</li>");
        out.println("</ul>");
        out.println("</div>");
        
        out.println("<div class='footer'>");
        out.println("<p>DevOps Learning Roadmap | Last updated: " + new java.util.Date() + "</p>");
        out.println("</div>");
        
        out.println("</div>"); // Close container
        out.println("</body>");
        out.println("</html>");
    }
}