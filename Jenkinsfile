pipeline {
    agent any
    stages {
        stage('Checkout') { steps { checkout scm } }
        stage('Build & Test') { steps { sh 'mvn test' } }
        stage('Package') { steps { sh 'mvn package' } }
        stage('Docker Build') { steps { sh 'docker build -t java-app-baseline .' } }
    }
}