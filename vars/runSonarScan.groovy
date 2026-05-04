def call(Map params = [:]) {
    if (!params.server) {
        error("runSonarScan requires 'server'")
    }
    if (!params.projectKey) {
        error("runSonarScan requires 'projectKey'")
    }
    if (!params.projectName) {
        error("runSonarScan requires 'projectName'")
    }

    def sources = params.sources ?: '.'
    def extraArgs = params.extraArgs ?: ''

    withSonarQubeEnv(params.server as String) {
        sh "sonar-scanner -Dsonar.projectKey=${params.projectKey} -Dsonar.projectName=${params.projectName} -Dsonar.sources=${sources} ${extraArgs}".trim()
    }
}
