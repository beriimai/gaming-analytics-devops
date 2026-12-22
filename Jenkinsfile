
pipeline {
    agent any

    environment {
        DISCORD_WEBHOOK = credentials('DISCORD_WEBHOOK')
    }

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

        stage('Trivy Security Gate') {
            steps {
                bat '''
                docker run --rm ^
                -v //var/run/docker.sock:/var/run/docker.sock ^
                aquasec/trivy:latest image ^
                --severity CRITICAL ^
                --exit-code 1 ^
                gaming-analytics:%BUILD_NUMBER%
                '''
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
            script {
                bat '''
                curl.exe -sS -H "Content-Type: application/json" ^
                -X POST ^
                -d "{\\"content\\":\\"BUILD #%BUILD_NUMBER% PASSED | Gaming Analytics pipeline completed successfully.\\"}" ^
                "%DISCORD_WEBHOOK%"
                '''
                echo 'Automated pipeline completed successfully!'
            }
        }

        failure {
            script {
                echo 'Pipeline failed!'
                bat '''
                curl.exe -sS -H "Content-Type: application/json" ^
                -X POST ^
                -d "{\\"content\\":\\"BUILD #%BUILD_NUMBER% FAILED | Check Jenkins Console Output: %BUILD_URL%console\\"}" ^
                "%DISCORD_WEBHOOK%"
                '''
            }
        }
    }
}
