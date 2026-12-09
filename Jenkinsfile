
pipeline {
    agent any

    options {
        timestamps()
        disableConcurrentBuilds()
        skipDefaultCheckout(true)
    }

    stages {

        stage('Checkout') {
            steps {
                echo 'Checking out source code from GitHub'
                checkout scm

                sh '''
                    echo "Git commit:"
                    git rev-parse --short HEAD
                    echo "Java version:"
                    java -version
                '''
            }
        }

        stage('Compile') {
            steps {
                echo 'Compiling Spring Boot application'
                sh './mvnw -B clean compile'
            }
        }

        stage('Unit and Integration Tests') {
            steps {
                withCredentials([
                        string(
                                credentialsId: 'student-db-password',
                                variable: 'DB_PASSWORD'
                        )
                ]) {
                    sh './mvnw -B test'
                }
            }

            post {
                always {
                    junit(
                            testResults: '**/target/surefire-reports/*.xml',
                            allowEmptyResults: false
                    )
                }
            }
        }

        stage('Package') {
            steps {
                echo 'Packaging Spring Boot application'
                sh './mvnw -B package -DskipTests'
            }
        }

        stage('Archive Artifact') {
            steps {
                archiveArtifacts(
                        artifacts: 'target/*.jar',
                        fingerprint: true
                )
            }
        }
    }

    post {
        success {
            echo 'CI PIPELINE SUCCESSFUL'
        }

        failure {
            echo 'CI PIPELINE FAILED - Check the failed stage and test reports'
        }

        always {
            echo "Build result: ${currentBuild.currentResult}"
        }
    }
}
