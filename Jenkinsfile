pipeline{
    agent any
    environment {
        NAMESPACE = "dev"
        REGISTRY = "local"
        SERVICE_A = "microservice-a"
        SERVICE_B = "microservice-b"
    }

    stages {
        stage('Checkout'){
            steps {
                checkout scm
            }
        }
        stage('Detect Changes'){
            steps{
                script {
                    def changedFiles = sh(
                        script: "git diff --name-only HEAD-1 HEAD",
                        returnStdout: true
                    ).trim()

                    env.BUILD_A = changedFiles.contains("${SERVICE_A}/") ? "true" : "false"
                    env.BUILD_B = changedFiles.contains("${SERVICE_B}/") ? "true" : "false"

                    echo "Build microservice-a: ${env.BUILD_A}"
                    echo "Build microservice-b: ${env.BUILD_B}"
                }
            }
        }
        stage('Maven Build & Tests') {
            parallel {
                stage('Build Microservice-a'){
                    when { expression { env.BUILD_A == "true "} }
                    steps {
                        dir("${SERVICE_A}") {
                            sh """
                               mvn clean verify -Pci
                            """
                        }
                    }
                }
            }
        }
        stage('Code Coverage'){
            steps {
                echo "Jacoco reports generated during mvn build"
            }
        }
        stage('Scan for hardcoded passwords'){
            steps {
                sh """
                  echo "Scanning for Passwords"
                  grep -Rni "password=" . || true
                  grep -Rni "secret" . || true
                """
            }
        }
        stage('Deploy to MiniKube'){
            steps {
                sh """
                 kubectl get ns ${NAMESPACE} || kubectl create ns ${NAMESPACE}
                """

                script {
                    if (env.BUILD_A == "true"){
                        sh """
                          kubectl apply -n ${NAMESPACE} -f ${SERVICE_A}/k8s/deployment.yaml
                          kubectl apply -n ${NAMESPACE} -f ${SERVICE_A}/k8/service.yaml
                        """
                    }
                    if(env.BUILD_B == "true"){
                        sh """
                          kubectl apply -n ${NAMESPACE} -f ${SERVICE_B}/k8s/deployment.yaml
                          kubectl apply -n ${NAMESPACE} -f ${SERVICE_B}/k8/service.yaml
                        """
                    }
                }
            }
        }
        stage('Port Forward Microservice-a'){
            when {expression {env.BUILD_A == "true"}}
            steps {
                sh """
                kubectl port-forward svc/${SERVICE_A} 8080:8080 -n ${NAMESPACE} &
                """
            }
        }

    }
    post {
        success {
            echo "Deployment Completed"
        }
        failure {
            echo "Pipeline FAiled"
        }
    }
}