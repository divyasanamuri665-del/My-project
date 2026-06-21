# Java Maven DevOps Application

A simple Java Maven application built for learning DevOps concepts: CI/CD, Docker, Jenkins, and testing.

## Project Structure

```
java-maven-app/
├── src/
│   ├── main/
│   │   └── java/
│   │       ├── Calculator.java
│   │       └── Main.java
│   └── test/
│       └── java/
│           └── CalculatorTest.java
├── target/                    # Build output
├── pom.xml                    # Maven configuration
├── Dockerfile                 # Docker image configuration
├── Jenkinsfile                # Jenkins Pipeline
├── .gitignore                 # Git ignore rules
└── README.md                  # This file
```

## Application Overview

**Calculator** - A simple calculator application that:
- Performs basic arithmetic operations (add, subtract, multiply, divide)
- Checks if numbers are prime
- Includes comprehensive JUnit tests
- Runs as a standalone Java application

## Prerequisites

Before running this project, ensure you have:
- Java 11 or higher installed
- Maven 3.6.0 or higher
- Docker installed
- Jenkins running on your EC2 instance
- Git installed

## Local Setup & Testing

### 1. Clone the Repository
```bash
git clone https://github.com/divyasanamuri665-del/java-maven-app.git
cd java-maven-app
```

### 2. Build the Project
```bash
mvn clean package
```

### 3. Run Unit Tests
```bash
mvn test
```

### 4. Run the Application
```bash
java -jar target/java-maven-app-1.0.0-jar-with-dependencies.jar
```

## Docker

### Build Docker Image
```bash
docker build -t java-maven-app:latest .
```

### Run Docker Container
```bash
docker run --rm java-maven-app:latest
```

## Jenkins CI/CD Pipeline

The `Jenkinsfile` defines the complete CI/CD pipeline with the following stages:

1. **Checkout** - Clones code from GitHub
2. **Build** - Compiles Maven project
3. **Test** - Runs JUnit test cases
4. **Build Docker Image** - Creates Docker image
5. **Run Docker Container** - Tests the Docker image
6. **Post Actions** - Reports results

### Jenkins Setup Instructions

1. **Create a new Pipeline job in Jenkins:**
   - Job name: `java-maven-app`
   - Pipeline script from SCM: Git

2. **Configure GitHub Webhook:**
   - GitHub Repo → Settings → Webhooks
   - Payload URL: `http://YOUR_EC2_IP:8080/github-webhook/`
   - Content type: `application/json`
   - Events: Push events

3. **Configure Jenkins Credentials:**
   - Jenkins → Credentials → Add GitHub token
   - Use for GitHub authentication

## Testing

The project includes comprehensive JUnit tests for all calculator functions:

```bash
# Run tests
mvn test

# Test output will show:
# - Addition, subtraction, multiplication, division
# - Prime number validation
# - Edge cases (division by zero, etc.)
```

## Troubleshooting

### Maven build fails
```bash
# Clear cache and rebuild
mvn clean install
```

### Docker build fails
```bash
# Build Maven project first
mvn clean package

# Then build Docker image
docker build -t java-maven-app .
```

### Jenkins can't find Docker
```bash
# Add Jenkins user to docker group (on EC2)
sudo usermod -a -G docker jenkins
sudo systemctl restart jenkins
```

## Learning Outcomes

By completing this project, you'll learn:
- ✅ Maven build tool configuration
- ✅ Unit testing with JUnit
- ✅ Docker containerization
- ✅ Jenkins CI/CD pipelines
- ✅ GitHub webhook integration
- ✅ Automated testing and deployment
- ✅ DevOps best practices

## Author

Created for DevOps learning and internship training.

## License

MIT License - Feel free to use and modify!
