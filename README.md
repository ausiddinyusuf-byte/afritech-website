# Afritech

A responsive one-page website for Afritech, a social media agency helping ambitious African brands grow online.

## Preview locally

Open `index.html` in a browser. The site is static and has no build step or external dependencies.

## Deployment

The GitHub Actions workflow in `.github/workflows/deploy.yml` publishes the site to GitHub Pages whenever changes are pushed to `main`.

## Android app

The Android project in `app/` is a native app with a local content planner, social media tips for Instagram, TikTok, and Facebook, illustrative creative concepts, and an email-based consultation request. It requires Android 7.0 or newer and uses application ID `com.ausiddinyusufbyte.afritech`. Saved content ideas stay on the device. The in-app privacy link opens [`privacy.html`](privacy.html).

The `Build Android app` workflow builds a debug APK for testing when Android project files change. Download it from the workflow run's **Artifacts** section and install it on an Android device. A debug APK is for testing, not for Google Play.

To build a signed Google Play App Bundle from **Actions → Build Android app → Run workflow**, first add these four encrypted repository secrets under **Settings → Secrets and variables → Actions**:

- `AFRITECH_UPLOAD_KEYSTORE_BASE64` — base64-encoded `.jks` upload keystore
- `AFRITECH_UPLOAD_STORE_PASSWORD` — keystore password
- `AFRITECH_UPLOAD_KEY_ALIAS` — key alias
- `AFRITECH_UPLOAD_KEY_PASSWORD` — key password

To create an upload key without a computer, you can use a private GitHub Codespace if your account has Codespaces access. From its terminal, run `keytool -genkeypair -v -keystore "$HOME/afritech-upload.jks" -storetype JKS -keyalg RSA -keysize 2048 -validity 10000 -alias afritech-upload -dname "CN=Afritech,O=Afritech"`, and enter strong passwords when prompted. Then run `base64 -w 0 "$HOME/afritech-upload.jks"` and paste that output into the `AFRITECH_UPLOAD_KEYSTORE_BASE64` secret. Set the other three secrets to the corresponding passwords and alias (`afritech-upload`). Back up the `.jks` file and both passwords somewhere private; never put them in this public repository or share them in chat.

Then select the **play_release** option when running the workflow and download the `afritech-google-play-aab` artifact. The repository build workflow never prints the signing values.

Google Play publishing also requires a store listing and completion of Play Console's app-content and policy declarations. Before releasing a paid app, verify your Play Console payments profile and merchant setup, and review the price shown to customers.
