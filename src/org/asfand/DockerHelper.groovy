package org.asfand

class DockerHelper {
    private final def script

    DockerHelper(def script) {
        this.script = script
    }

    void buildImage(String name, String tag, String context = '.') {
        script.sh("docker build -t ${name}:${tag} ${context}")
    }

    void pushImage(String name, String tag) {
        script.sh("docker push ${name}:${tag}")
    }
}
