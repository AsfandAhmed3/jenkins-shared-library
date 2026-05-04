import org.asfand.NotificationService

def call(Map params = [:]) {
    if (!params.message) {
        error("notifySlack requires 'message'")
    }
    if (!params.webhook) {
        error("notifySlack requires 'webhook'")
    }

    def service = new NotificationService(this)
    service.sendSlack(params.message as String, params.webhook as String)
}
