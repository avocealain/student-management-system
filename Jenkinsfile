
pipeline {

    agent any

    parameters {
        booleanParam(
            name: 'RUN_TESTS',
            defaultValue: true,
            description: 'Executer les tests unitaires JUnit ?'
        )

        choice(
            name: 'BUILD_VERSION',
            choices: ['development', 'staging', 'production'],
            description: 'Selectionner le type de build'
        )
    }


    environment {
        MAVEN_HOME = 'C:\\Program Files\\Apache\\maven3.9.16'
        PROJECT_NAME = 'Student-Management-System'
    }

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
                bat '"%MAVEN_HOME%\\bin\\mvn.cmd" clean compile'
                echo "Type de build : ${params.BUILD_VERSION}"
            }
        }

        stage('Test') {
            when {
                expression { return params.RUN_TESTS }
            }
            steps {
                echo 'Execution des tests JUnit...'
                bat '"%MAVEN_HOME%\\bin\\mvn.cmd" test'
            }
        }

        stage('Package') {
            steps {
                echo 'Generation du fichier JAR...'
                bat '"%MAVEN_HOME%\\bin\\mvn.cmd" package -DskipTests'
            }
        }

        stage('Main Branch Validation') {
            when {
                branch 'main'
            }
            steps {
                echo 'Validation executee sur la branche main.'
            }
        }
    }

    post {

        always {
            junit allowEmptyResults: true,
                  testResults: '**/target/surefire-reports/*.xml'
        }

        success {
            archiveArtifacts artifacts: 'target/*.jar',
                             fingerprint: true

            echo 'Pipeline termine avec succes !'
        }

        failure {
            echo 'Le pipeline a echoue. Consultez les logs.'
        }

        cleanup {
            echo 'Fin du traitement Jenkins.'
        }
    }
}
