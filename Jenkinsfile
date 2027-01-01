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
                sh 'docker build --pull=false -t krishnakumarbk/ems-backend:latest ./backend'
                sh 'docker build --pull=false -t krishnakumarbk/ems-frontend:latest ./frontend'
            }
        }

        stage('Replace Running Containers') {
            steps {
                sh 'docker-compose -p employee-management-system up -d --force-recreate backend frontend'
            }
        }

        stage('Clean Old Images') {
            steps {
                sh 'docker image prune -f'
            }
        }
    }
}