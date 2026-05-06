package org.yourteam

class NotificationService {
    def script

    NotificationService(script) {
        this.script = script
    }

    def sendSlack(message) {
        script.echo "Slack: ${message}"
    }

    def sendEmail(to, subject, body) {
        script.echo "Email sent to ${to} with subject ${subject}"
    }
}