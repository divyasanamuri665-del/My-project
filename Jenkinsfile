pipeline {
    agent any
    
    environment {
        DOCKER_IMAGE = "divyasanamuri665-del/java-maven-app"
        DOCKER_TAG = "${BUILD_NUMBER}"
    }
    
    stages {
        stage('Checkout') {
            steps {
                echo 'Checking out from GitHub...'
                checkout scm
            }
        }
        
        stage('Build') {
            steps {
                echo 'Building Maven project...'
                sh 'mvn clean package -DskipTests'
            }
        }
        
        stage('Test') {
            steps {
                echo 'Running JUnit tests...'
                sh 'mvn test'
            }
        }
        
        stage('Build Docker Image') {
            steps {
                echo 'Building Docker image...'
                sh 'docker build -t ${DOCKER_IMAGE}:${DOCKER_TAG} .'
                sh 'docker tag ${DOCKER_IMAGE}:${DOCKER_TAG} ${DOCKER_IMAGE}:latest'
            }
        }
        
        stage('Run Docker Container') {
            steps {
                echo 'Running Docker container...'
                sh 'docker run --rm ${DOCKER_IMAGE}:${DOCKER_TAG}'
            }
        }
    }
    
    post {
        always {
            echo 'Pipeline completed!'
            junit 'target/surefire-reports/**/*.xml'
        }
        
        success {
            echo 'Pipeline succeeded! Application is ready.'
        }
        
        failure {
            echo 'Pipeline failed! Check logs for details.'
        }
    }
}
