package org.asfand

class NotificationService {
    private final def script

    NotificationService(def script) {
        this.script = script
    }

    void sendSlack(String message, String webhook) {
        script.withEnv(["SLACK_WEBHOOK=${webhook}"]) {
            script.sh('curl -s -X POST -H "Content-type: application/json" --data "{\\"text\\":\\"' + message + '\\"}" "$SLACK_WEBHOOK"')
        }
    }

    void sendEmail(String to, String subject, String body) {
        script.mail(to: to, subject: subject, body: body)
    }
}
