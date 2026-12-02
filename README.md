# Android To GitHub Sender

Independent Android project, version 1.0.

## Current scope
- Account Info: shows the current connection state.
- Sign in: opens GitHub's official sign-in page in the browser.
- Sign up: opens GitHub's official registration page in the browser.
- GitHub Actions workflow: builds the Android debug APK on pushes to any branch and supports manual runs.

## Authentication limitation
Opening GitHub's website is not the same as authorizing this Android app. A later version must add a registered GitHub OAuth App or GitHub App flow before it can securely obtain an API token and display authenticated account details.

## Build
Open this folder in Android Studio and run the `app` configuration, or run `gradle assembleDebug` with Android SDK and JDK 17 installed.
