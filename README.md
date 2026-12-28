# Afritech

A responsive one-page website for Afritech, a social media agency helping ambitious African brands grow online.

## Preview locally

Open `index.html` in a browser. The site is static and has no build step or external dependencies.

## Deployment

The GitHub Actions workflow in `.github/workflows/deploy.yml` publishes the site to GitHub Pages whenever changes are pushed to `main`.

## Android app

The Android project in `app/` wraps the live Afritech site in a native Android WebView. It requires Android 7.0 or newer and uses application ID `com.ausiddinyusufbyte.afritech`.

The `Build Android app` workflow builds a debug APK for testing when Android project files change. Download it from the workflow run's **Artifacts** section and install it on an Android device. A debug APK is for testing, not for Google Play.

Publishing on Google Play requires an eligible Google Play Developer account, a release signing key, and the store listing and policy details. Create the developer account before preparing a signed release; keep its credentials and signing key private.
