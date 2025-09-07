<!DOCTYPE html>
<html>
<head>
    <title>DevOps Information Portal</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 0;
            padding: 0;
            background-color: #f4f4f4;
            color: #333;
        }
        .container {
            max-width: 1000px;
            margin: 0 auto;
            padding: 20px;
        }
        header {
            background: #4CAF50;
            color: white;
            padding: 20px 0;
            text-align: center;
            border-radius: 8px 8px 0 0;
        }
        .content {
            background: white;
            padding: 30px;
            border-radius: 0 0 8px 8px;
            box-shadow: 0 0 10px rgba(0,0,0,0.1);
        }
        h1 {
            margin: 0;
        }
        .nav {
            margin: 20px 0;
            text-align: center;
        }
        .btn {
            display: inline-block;
            padding: 10px 20px;
            background: #4CAF50;
            color: white;
            text-decoration: none;
            border-radius: 4px;
            margin: 0 10px;
            transition: background 0.3s;
        }
        .btn:hover {
            background: #367c39;
        }
        .feature-list {
            line-height: 1.6;
        }
        .footer {
            margin-top: 30px;
            padding-top: 10px;
            border-top: 1px solid #ddd;
            color: #666;
            font-size: 0.9em;
            text-align: center;
        }
    </style>
</head>
<body>
    <div class="container">
        <header>
            <h1>DevOps Information Portal</h1>
            <p>Learn about DevOps practices, principles, and benefits</p>
        </header>
        
        <div class="content">
            <div class="nav">
                <a href="devops" class="btn">Detailed DevOps Information</a>
            </div>
            
            <h2>Welcome to our DevOps Learning Platform</h2>
            <p>This application demonstrates DevOps in action:</p>
            
            <ul class="feature-list">
                <li><strong>Development:</strong> Java application developed following best practices</li>
                <li><strong>Build Automation:</strong> Maven used for dependency management and building</li>
                <li><strong>Packaging:</strong> Application packaged as WAR file for portability</li>
                <li><strong>Deployment:</strong> Automated deployment to Apache Tomcat server</li>
                <li><strong>Operation:</strong> Running on a Tomcat server with monitoring capabilities</li>
            </ul>
            
            <h3>What You'll Learn</h3>
            <p>Click the button above to explore comprehensive information about:</p>
            <ul>
                <li>What DevOps is and why it matters</li>
                <li>Key DevOps practices and methodologies</li>
                <li>Roles and responsibilities in DevOps teams</li>
                <li>Benefits of implementing DevOps in organizations</li>
            </ul>
            
            <div class="footer">
                <p>This application was built and deployed using DevOps principles | Current time: <%= new java.util.Date() %></p>
            </div>
        </div>
    </div>
</body>
</html>