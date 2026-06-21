# Complete DevOps Setup Guide

This guide walks you through setting up a complete CI/CD pipeline with EC2, Jenkins, Maven, Docker, and GitHub.

---

## Phase 1: EC2 Instance Setup

### 1.1 Install Required Tools on EC2

SSH into your EC2 instance and run:

```bash
# For Amazon Linux
sudo yum update -y
sudo yum install -y java-11-openjdk java-11-openjdk-devel
sudo yum install -y maven
sudo yum install -y git
sudo amazon-linux-extras install -y docker
sudo systemctl start docker
sudo systemctl enable docker

# Add EC2 user and Jenkins to docker group
sudo usermod -aG docker ec2-user
sudo usermod -aG docker jenkins

# Verify installations
java -version
mvn -version
git --version
docker --version
```

**For Ubuntu-based EC2:**
```bash
sudo apt update -y
sudo apt install -y openjdk-11-jdk maven git docker.io
sudo systemctl start docker
sudo systemctl enable docker
sudo usermod -aG docker ubuntu
sudo usermod -aG docker jenkins
```

### 1.2 Verify Jenkins Installation

```bash
# Check if Jenkins is running
sudo systemctl status jenkins

# If not running, start it
sudo systemctl start jenkins
sudo systemctl enable jenkins

# Get Jenkins initial admin password
sudo cat /var/lib/jenkins/secrets/initialAdminPassword
```

**Jenkins URL:** `http://YOUR_EC2_PUBLIC_IP:8080`

---

## Phase 2: GitHub Repository Setup

### 2.1 Create GitHub Repository

1. Go to GitHub: https://github.com/new
2. Repository name: `java-maven-app`
3. Description: `Simple Java Maven app with CI/CD`
4. Make it **Public** (for webhook access)
5. Click **Create repository**

### 2.2 Push Project Files to GitHub

On your **local machine**:

```bash
# Create project directory
mkdir java-maven-app
cd java-maven-app

# Initialize git
git init
git config user.name "Your Name"
git config user.email "your.email@example.com"

# Create directory structure
mkdir -p src/main/java/com/devops
mkdir -p src/test/java/com/devops

# Copy the files created earlier:
# - pom.xml (root)
# - src/main/java/com/devops/Calculator.java
# - src/main/java/com/devops/Main.java
# - src/test/java/com/devops/CalculatorTest.java
# - Dockerfile (root)
# - Jenkinsfile (root)
# - .gitignore (root)
# - README.md (root)

# Add files to git
git add .
git commit -m "Initial project setup with Maven, Docker, and Jenkins"

# Connect to remote and push
git remote add origin https://github.com/divyasanamuri665-del/java-maven-app.git
git branch -M main
git push -u origin main
```

---

## Phase 3: Jenkins Configuration

### 3.1 Create Jenkins Pipeline Job

1. Open Jenkins: `http://YOUR_EC2_IP:8080`
2. Click **New Item**
3. Job name: `java-maven-app-pipeline`
4. Select **Pipeline**
5. Click **OK**

### 3.2 Configure Pipeline

In the job configuration:

**Pipeline section:**
- Definition: `Pipeline script from SCM`
- SCM: `Git`
- Repository URL: `https://github.com/divyasanamuri665-del/java-maven-app.git`
- Credentials: (Leave empty for public repo, or add GitHub token)
- Branch: `*/main`
- Script Path: `Jenkinsfile`

### 3.3 Add GitHub Webhook

**On Jenkins:**
1. Jenkins → Manage Jenkins → Manage Plugins
2. Search and install: `GitHub Integration Plugin`
3. Restart Jenkins: `sudo systemctl restart jenkins`

**On GitHub:**
1. Go to your repository: Settings → Webhooks → Add webhook
2. Payload URL: `http://YOUR_EC2_PUBLIC_IP:8080/github-webhook/`
3. Content type: `application/json`
4. Which events: `Just the push event`
5. Click **Add webhook**

---

## Phase 4: Test the Complete Pipeline

### 4.1 Manual Test (First Run)

```bash
# On your EC2 instance
cd /tmp
git clone https://github.com/divyasanamuri665-del/java-maven-app.git
cd java-maven-app

# Test Maven build
mvn clean package

# Test Docker build
docker build -t java-maven-app:1.0 .

# Test running container
docker run --rm java-maven-app:1.0
```

### 4.2 Trigger Jenkins Pipeline

**Option 1: Manual Trigger**
- Open Jenkins job → Click **Build Now**

**Option 2: GitHub Push (Automated)**
- Make a small change to README.md
- Commit and push to GitHub
- Jenkins will automatically trigger

### 4.3 Monitor Pipeline Execution

1. Click on the build number
2. View Console Output to see:
   - GitHub checkout
   - Maven build
   - Test execution
   - Docker image build
   - Container execution

---

## Phase 5: Verify Everything Works

### 5.1 Check Build Success

```bash
# SSH into EC2
ssh -i your-key.pem ec2-user@YOUR_EC2_IP

# View Jenkins logs
sudo tail -f /var/log/jenkins/jenkins.log

# Check Docker images created by Jenkins
docker images | grep java-maven-app
```

### 5.2 View Test Reports

In Jenkins:
- Go to your pipeline job
- Click **Last successful build**
- Scroll down to see **Test Results**

### 5.3 Check Built Artifacts

```bash
# List built artifacts
ls -la /var/lib/jenkins/workspace/java-maven-app-pipeline/target/

# You should see:
# - java-maven-app-1.0.0.jar
# - java-maven-app-1.0.0-jar-with-dependencies.jar
# - surefire-reports/ (test reports)
```

---

## Phase 6: Troubleshooting

### Problem: Jenkins can't find Maven

```bash
# Install Maven globally
sudo yum install -y maven

# Set MAVEN_HOME in Jenkins
# Jenkins → Manage Jenkins → Global Tool Configuration
# Maven installations → Add Maven → Name: Maven, Use default
```

### Problem: Docker permission denied

```bash
# Add Jenkins to docker group
sudo usermod -aG docker jenkins
sudo systemctl restart jenkins
```

### Problem: GitHub webhook not triggering

1. Check webhook delivery: GitHub Repo → Settings → Webhooks → Recent Deliveries
2. Verify Jenkins URL is accessible from GitHub
3. Ensure Jenkins has **GitHub Integration Plugin** installed

### Problem: Tests failing

```bash
# Run tests locally to debug
mvn clean test -X

# Check test reports
cat target/surefire-reports/TEST-com.devops.CalculatorTest.xml
```

---

## Phase 7: Next Steps (Advanced)

### Deploy to Docker Registry
```bash
# Push to Docker Hub
docker login
docker push divyasanamuri665-del/java-maven-app:latest
```

### Add Deployment Stage
- Modify Jenkinsfile to push to Docker registry
- Add deployment to another EC2 instance or container service

### Add Code Quality Analysis
- Add SonarQube integration
- Add code coverage reports

### Add Notifications
- Slack/Email notifications on build success/failure
- GitHub status checks

---

## Summary

You've successfully set up:
✅ EC2 instance with Docker, Maven, Java, Jenkins
✅ GitHub repository with project code
✅ Jenkins pipeline with automated build, test, and Docker stages
✅ GitHub webhook for automatic trigger on push
✅ Complete CI/CD workflow

**Your pipeline flow:**
```
Push to GitHub → Webhook triggers Jenkins → 
Build & Test → Docker image created → 
Container runs successfully
```

**Congratulations! 🎉 You now have a production-ready DevOps pipeline!**

For questions or troubleshooting, refer to the official docs:
- Maven: https://maven.apache.org/
- Jenkins: https://jenkins.io/doc/
- Docker: https://docs.docker.com/
- GitHub: https://docs.github.com/
