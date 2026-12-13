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
                sh '''
                    if [ -f ./gradlew ]; then
                        chmod +x ./gradlew
                        ./gradlew clean build -x test
                    else
                        gradle clean build -x test
                    fi
                '''
            }
        }
    }

    post {
        success {
            echo '建置成功！'
        }
        failure {
            echo '建置失敗，請查看日誌'
        }
    }
}