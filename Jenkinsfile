
pipeline {
    agent any

    options {
        skipDefaultCheckout(true)
        timestamps()
    }

    stages {

        stage('Checkout') {
            steps {
                echo 'Recuperation du code source...'
                checkout scm
            }
        }

        stage('Build') {
            steps {
                echo 'Nettoyage et compilation...'
                bat '"C:\\Program Files\\Apache\\maven3.9.16\\bin\\mvn.cmd" clean compile'
            }
        }

        stage('Test') {
            steps {
                echo 'Execution des tests JUnit...'
                bat '"C:\\Program Files\\Apache\\maven3.9.16\\bin\\mvn.cmd" test'
            }
        }

        stage('Package') {
            steps {
                echo 'Generation du fichier JAR...'
                bat '"C:\\Program Files\\Apache\\maven3.9.16\\bin\\mvn.cmd" package -DskipTests'
            }
        }
    }

    post {
        always {
            junit '**/target/surefire-reports/*.xml'
        }

        success {
            archiveArtifacts artifacts: 'target/*.jar',
                             fingerprint: true
            echo 'Pipeline termine avec succes !'
        }

        failure {
            echo 'Le pipeline a echoue. Consultez les logs.'
        }
    }
}