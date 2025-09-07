<!DOCTYPE html>
<html>
<head>
    <title>DevOps Information Portal</title>
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            margin: 0;
            padding: 0;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: #333;
            min-height: 100vh;
        }
        .container {
            max-width: 1200px;
            margin: 0 auto;
            padding: 20px;
        }
        header {
            background: rgba(255, 255, 255, 0.95);
            color: #333;
            padding: 40px 0;
            text-align: center;
            border-radius: 15px;
            margin-bottom: 30px;
            box-shadow: 0 10px 30px rgba(0,0,0,0.1);
        }
        .content {
            background: rgba(255, 255, 255, 0.95);
            padding: 40px;
            border-radius: 15px;
            box-shadow: 0 10px 30px rgba(0,0,0,0.1);
        }
        h1 {
            margin: 0;
            font-size: 3em;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            -webkit-background-clip: text;
            -webkit-text-fill-color: transparent;
        }
        .nav {
            display: flex;
            justify-content: center;
            gap: 20px;
            margin: 30px 0;
            flex-wrap: wrap;
        }
        .btn {
            padding: 15px 30px;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            text-decoration: none;
            border-radius: 8px;
            transition: all 0.3s;
            border: none;
            cursor: pointer;
            font-size: 1.1em;
            font-weight: 600;
        }
        .btn:hover {
            transform: translateY(-3px);
            box-shadow: 0 8px 20px rgba(0,0,0,0.2);
        }
        .feature-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
            gap: 25px;
            margin: 40px 0;
        }
        .feature-card {
            background: white;
            padding: 25px;
            border-radius: 10px;
            box-shadow: 0 5px 15px rgba(0,0,0,0.08);
            transition: transform 0.3s;
            text-align: center;
        }
        .feature-card:hover {
            transform: translateY(-5px);
            box-shadow: 0 10px 25px rgba(0,0,0,0.15);
        }
        .feature-card h3 {
            color: #667eea;
            margin-top: 0;
        }
        .icon {
            font-size: 3em;
            margin-bottom: 15px;
        }
        .footer {
            margin-top: 50px;
            padding-top: 20px;
            border-top: 1px solid rgba(255,255,255,0.3);
            color: white;
            text-align: center;
        }
        .stats {
            display: flex;
            justify-content: space-around;
            margin: 30px 0;
            flex-wrap: wrap;
        }
        .stat-item {
            text-align: center;
            padding: 20px;
        }
        .stat-number {
            font-size: 2.5em;
            font-weight: bold;
            color: #667eea;
            margin: 10px 0;
        }
    </style>
</head>
<body>
    <div class="container">
        <header>
            <h1>DevOps Learning Portal</h1>
            <p>Your comprehensive guide to DevOps practices, tools, and career development</p>
            
            <div class="stats">
                <div class="stat-item">
                    <div class="stat-number">3</div>
                    <div>Comprehensive Guides</div>
                </div>
                <div class="stat-item">
                    <div class="stat-number">50+</div>
                    <div>DevOps Tools Covered</div>
                </div>
                <div class="stat-item">
                    <div class="stat-number">∞</div>
                    <div>Learning Opportunities</div>
                </div>
            </div>
        </header>
        
        <div class="content">
            <div class="nav">
                <a href="devops" class="btn">DevOps Overview</a>
                <a href="tools" class="btn">DevOps Tools</a>
                <a href="roadmap" class="btn">Learning Roadmap</a>
            </div>
            
            <h2 style="text-align: center; color: #667eea;">Welcome to Your DevOps Journey</h2>
            <p style="text-align: center; font-size: 1.2em;">This interactive portal is designed to help you understand, learn, and implement DevOps practices effectively.</p>
            
            <div class="feature-grid">
                <div class="feature-card">
                    <div class="icon">📚</div>
                    <h3>Learn Fundamentals</h3>
                    <p>Understand core DevOps concepts, principles, and practices that transform software delivery.</p>
                </div>
                
                <div class="feature-card">
                    <div class="icon">🛠️</div>
                    <h3>Explore Tools</h3>
                    <p>Discover essential DevOps tools for CI/CD, containerization, monitoring, and infrastructure automation.</p>
                </div>
                
                <div class="feature-card">
                    <div class="icon">🗺️</div>
                    <h3>Follow Roadmap</h3>
                    <p>Get guided learning paths to build your DevOps skills and advance your career systematically.</p>
                </div>
            </div>
            
            <div style="text-align: center; margin: 40px 0;">
                <h3>Why Choose DevOps?</h3>
                <p>DevOps isn't just about tools—it's a cultural shift that brings development and operations together to deliver better software faster.</p>
                <p>Organizations that adopt DevOps practices deploy code up to 30 times more frequently and have 60 times fewer failures.</p>
            </div>
            
            <div class="footer">
                <p>DevOps Information Portal | Built with Java Servlets, JSP, and deployed on Apache Tomcat</p>
                <p>Current time: <%= new java.util.Date() %></p>
            </div>
        </div>
    </div>
</body>
</html>