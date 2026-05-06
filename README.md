# Jenkins Shared Library

This repository contains reusable Jenkins pipeline components.

## Vars (Global Steps)
- notifySlack: Sends Slack notifications
- buildAndPushImage: Builds and pushes Docker images
- runSonarScan: Runs sonar scan step

## Classes (src)
- NotificationService: Handles Slack & Email notifications
- DockerHelper: Handles Docker build and push operations

## Usage Example

@Library('jenkins-shared-library') _

notifySlack(message: "Build Successful")