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
                sh 'mvn clean package'
            }
        }
        stage('Docker Build') {
            steps {
                sh 'docker build -t gaming-analytics:${BUILD_NUMBER} -t gaming-analytics:latest .'
            }
        }
        stage('Run & Cleanup') {
            steps {
                sh 'docker run --rm gaming-analytics:latest'
                sh 'docker image prune -f'
            }
        }
    }
    post {
        success {
            echo 'Automated pipeline completed successfully!'
        }
    }
}
