def call(Map params) {
    if (!params.name || !params.tag) {
        error "name and tag required"
    }
    sh "docker build -t ${params.name}:${params.tag} ."
    sh "docker push ${params.name}:${params.tag}"
}