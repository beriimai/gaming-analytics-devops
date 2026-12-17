pipeline {
    agent any
    stages {
        stage('Checkout') {
            steps {
                echo 'Code pulled automatically from GitHub.'
            }
        }
        stage('Build (Maven)') {
            steps {
                bat 'mvn clean package'
            }
        }
        stage('Docker Build') {
            steps {
                bat 'docker build -t gaming-analytics:%BUILD_NUMBER% -t gaming-analytics:latest .'
            }
        }
        stage('Run & Cleanup') {
            steps {
                bat 'docker run --rm gaming-analytics:latest'
                bat 'docker image prune -f'
            }
        }
    }
    post {
        success {
            echo 'Automated pipeline completed successfully!'
        }
    }
}
