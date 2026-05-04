import org.asfand.DockerHelper

def call(Map params = [:]) {
    if (!params.name) {
        error("buildAndPushImage requires 'name'")
    }
    if (!params.tag) {
        error("buildAndPushImage requires 'tag'")
    }

    def context = params.context ?: '.'
    def helper = new DockerHelper(this)
    helper.buildImage(params.name as String, params.tag as String, context as String)
    helper.pushImage(params.name as String, params.tag as String)
}
