def call(Map params) {
    if (!params.message) {
        error "message is required"
    }
    echo "Sending Slack message: ${params.message}"
}