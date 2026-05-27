pipeline {
    agent any

    environment {
        nombre = 'api-portal-operaciones-gw'
        kubernetesServer = '192.168.100.161'
        kubernetesUser = 'aramirez'
        kubernetesPass = 'dev123'
        nexusurlPublica = '192.168.100.161:8082'
        nexusurlLocal = '192.168.100.161:5001'
        tag = 'development'
    }

    stages {
        stage ('Build jar') {
            steps {
                sh 'mvn clean package -DskipTests'
            }
            post {
                success {
                    echo 'archivando proyecto empaquetado'
                    archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
                }
            }
        }
        stage ('Build Container') {
            steps {
                script {
                    echo 'pasamos a construir la imagen'
                    def image = docker.build("${nombre}:${tag}")
                    sh "docker tag ${nombre}:${tag} ${nexusurlLocal}/${nombre}:${tag}"
                    sh "docker tag ${nombre}:${tag} ${nexusurlPublica}/${nombre}:${tag}"
                }
            }
            post {
                success {
                    sh "docker rmi -f ${nombre}:${tag}"
                }
            }
        }

        stage ('Push Container Nexus Local') {
            steps {
                script {
                    echo 'pasamos la imagen por puerto local al nexus'
                    docker.withRegistry("http://${nexusurlLocal}", 'docker-dev') {
                        sh "docker push ${nexusurlLocal}/${nombre}:${tag}"
                    }
                }
            }
            post {
                success {
                    sh "docker rmi -f ${nexusurlLocal}/${nombre}:${tag}"
                }
            }
        }

        stage ('Push Container Nexus Public') {
            steps {
                script {
                    echo 'pasamos la imagen por puerto publico al nexus'
                    docker.withRegistry("http://${nexusurlPublica}", 'nexus-dev') {
                        sh "docker push ${nexusurlPublica}/${nombre}:${tag}"
                    }
                }
            }
            post {
                success {
                    sh "docker rmi -f ${nexusurlPublica}/${nombre}:${tag}"
                }
            }
        }
        stage ('Deploy Container') {
            steps {
                script{
                    echo 'Desplegando en Kubernetes...'

                    // Verificar archivos de configuración
                    sh "ls -la ./kubernetes/"

                    // Aplicar configuraciones de Kubernetes
                    sh "kubectl apply -f ./kubernetes/k8s-namespace.yml"
                    sh "kubectl apply -f ./kubernetes/k8s-deployment.yml"
                    sh "kubectl apply -f ./kubernetes/k8s-service.yml"

                     // Forzamos a que tome los cambios que se hayan publicado
                    sh "kubectl rollout restart deployment ${nombre} -n portal-operaciones"


                    // Verificar despliegue
                    sh "kubectl get pods -n default"
                    sh "kubectl get services -n default"

                    echo 'Despliegue completado exitosamente!'
                }
            }
        }


    }
    post {
        success {
            echo 'Deployment completed successfully!'
        }
        failure {
            echo 'Deployment failed!'
        }
    }
}
