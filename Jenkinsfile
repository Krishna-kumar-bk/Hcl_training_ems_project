pipeline {
    agent any

    stages {
        stage('Pull Latest Code') {
            steps {
                git branch: 'krish', url: 'https://github.com/Krishna-kumar-bk/Hcl_training_ems_project.git'
            }
        }

        stage('Build Docker Images') {
            steps {
                bat 'docker build --pull=false -t krishnakumarbk/ems-backend:latest ./backend'
                bat 'docker build --pull=false -t krishnakumarbk/ems-frontend:latest ./frontend'
            }
        }

        stage('Replace Running Containers') {
            steps {
                bat 'docker compose up -d --force-recreate backend frontend'
            }
        }

        stage('Clean Old Images') {
            steps {
                bat 'docker image prune -f'
            }
        }
    }
}