# Jenkins Shared Library

This shared library provides reusable steps and helpers for Jenkins pipelines.

## Structure
- `vars/`: global steps callable directly from Jenkinsfile
- `src/org/asfand/`: Groovy helper classes

## Global Steps
- `notifySlack(message:, webhook:)`: Send a Slack notification message.
- `buildAndPushImage(name:, tag:, context:)`: Build and push a Docker image.
- `runSonarScan(server:, projectKey:, projectName:, sources:, extraArgs:)`: Run SonarQube scan.

## Helper Classes
- `NotificationService`: Slack and email helpers.
- `DockerHelper`: Docker build and push helpers.

## Example Usage
```groovy
@Library('jenkins-shared-library') _

pipeline {
  agent any
  stages {
    stage('Notify') {
      steps {
        notifySlack(message: 'Build started', webhook: env.SLACK_WEBHOOK)
      }
    }
  }
}
```
