pipeline {
    agent any

    stages {

        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                echo 'Checking Java application'
                bat 'javac Calculator.java'
            }
        }

        stage('Test') {
            steps {
                echo 'Executing automated tests'
                bat 'java Calculator'
            }
        }

        stage('Run Application') {
            steps {
                bat 'java Calculator'
            }
        }
    }

    post {
        success {
            echo 'CI Pipeline completed successfully'
        }

        failure {
            echo 'CI Pipeline failed'
        }
    }
}
