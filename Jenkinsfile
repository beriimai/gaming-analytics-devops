pipeline {
    agent any
    environment {
        // Set this in Jenkins job config or Secret Text credential (never commit the real URL to GitHub)
        DISCORD_WEBHOOK = "${env.DISCORD_WEBHOOK ?: ''}"
    }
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
        stage('Trivy Security Gate') {
            steps {
                sh 'docker run --rm -v /var/run/docker.sock:/var/run/docker.sock aquasec/trivy image --severity CRITICAL --exit-code 1 gaming-analytics:${BUILD_NUMBER}'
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
            script {
                if (env.DISCORD_WEBHOOK) {
                    sh '''
                      curl -H "Content-Type: application/json" \
                      -X POST \
                      -d '{"content": "✅ BUILD #'"${BUILD_NUMBER}"' PASSED | Zero critical bugs — ready to ship!"}' \
                      "$DISCORD_WEBHOOK"
                    '''
                }
                echo 'Automated pipeline completed successfully!'
            }
        }
        failure {
            script {
                if (env.DISCORD_WEBHOOK) {
                    sh '''
                      curl -H "Content-Type: application/json" \
                      -X POST \
                      -d '{"content": "🚨 BUILD #'"${BUILD_NUMBER}"' FAILED | Someone broke the build. Check Console Output!"}' \
                      "$DISCORD_WEBHOOK"
                    '''
                }
                echo 'Pipeline failed!'
            }
        }
    }
}