#!/bin/bash

# DevOps Project Setup Script
# This script helps you set up the complete project locally and push to GitHub

set -e

echo "=================================================="
echo "Java Maven DevOps Project - Setup Script"
echo "=================================================="

# Step 1: Create directory structure
echo ""
echo "Step 1: Creating project directory structure..."
mkdir -p java-maven-app
cd java-maven-app
mkdir -p src/main/java/com/devops
mkdir -p src/test/java/com/devops

# Step 2: Copy files from the session folder
echo "Step 2: Copying project files..."
# You'll need to manually copy these files or use the commands below

echo ""
echo "=================================================="
echo "MANUAL SETUP INSTRUCTIONS:"
echo "=================================================="
echo ""
echo "1. Download all files from your session folder (files/ directory)"
echo ""
echo "2. Create the following directory structure:"
echo "   java-maven-app/"
echo "   ├── src/"
echo "   │   ├── main/java/com/devops/"
echo "   │   │   ├── Calculator.java"
echo "   │   │   └── Main.java"
echo "   │   └── test/java/com/devops/"
echo "   │       └── CalculatorTest.java"
echo "   ├── pom.xml"
echo "   ├── Dockerfile"
echo "   ├── Jenkinsfile"
echo "   ├── .gitignore"
echo "   ├── README.md"
echo "   └── SETUP_GUIDE.md"
echo ""
echo "3. Push to GitHub:"
echo "   cd java-maven-app"
echo "   git init"
echo "   git config user.name 'Your Name'"
echo "   git config user.email 'your.email@example.com'"
echo "   git add ."
echo "   git commit -m 'Initial project setup'"
echo "   git remote add origin https://github.com/divyasanamuri665-del/java-maven-app.git"
echo "   git branch -M main"
echo "   git push -u origin main"
echo ""
echo "=================================================="
