# Afritech

A responsive one-page website for Afritech, a social media agency helping ambitious African brands grow online.

## Preview locally

Open `index.html` in a browser. The site is static and has no build step or external dependencies.

## Deployment

The GitHub Actions workflow in `.github/workflows/deploy.yml` publishes the site to GitHub Pages whenever changes are pushed to `main`.

## Android app

The Android project in `app/` is a native app with a local content planner, social media tips for Instagram, TikTok, and Facebook, illustrative creative concepts, and an email-based consultation request. It requires Android 7.0 or newer and uses application ID `com.ausiddinyusufbyte.afritech`. Saved content ideas stay on the device. The in-app privacy link opens [`privacy.html`](privacy.html).

The `Build Android app` workflow builds a debug APK for testing when Android project files change. Download it from the workflow run's **Artifacts** section and install it on an Android device. A debug APK is for testing, not for Google Play.

Google Play publishing requires a signed Android App Bundle, a store listing, and completion of Play Console's app-content and policy declarations. The current build workflow produces a debug APK for testing, not the signed App Bundle needed for Play. Do not share your Play Console credentials or upload signing key. Before choosing a paid price, make sure the Play Console payments profile and merchant setup are complete.
