# Ergo-L Hardware Input — clean fork

Minimal Android 10+ input method for a physical QWERTY keyboard (USB/Bluetooth).
Fork of [komiruu/ErgoLHardwareInput](https://github.com/komiruu/ErgoLHardwareInput); original implementation credited to Komiru and his AI-assisted work. Upstream has no explicit license; this fork does not claim to relicense its code.

## Install

1. Open **Actions → Build clean APK → latest successful run → Artifacts → ErgoL-clean-APK**.
2. Extract the ZIP and install the APK. Check SHA256SUMS if desired.
3. Enable **Ergo-L Hardware (Clean)** in Android's input method settings and select it.
4. Leave the physical keyboard in US QWERTY. There is no on-screen keyboard.

The fork has its own application ID, distinct from upstream. Test with a text editor first, then Keybr in your browser. Keybr compatibility is not yet verified on a real device: the IME commits Unicode text rather than synthesizing physical key events.

## Privacy

No logging code, no file access, no network permission, no accessibility service, no analytics, no AndroidX/Material runtime libraries. The IME retains only the pending dead-key marker in memory; it is cleared when input starts/finishes or is cancelled. No backup; only the system-protected input method service is exported. Release APK is non-debuggable and unobfuscated for inspection.

Composition tables are inherited from upstream, not independently exhaustively validated against the official Ergo-L layout. Unknown compositions retain the next printable character. Backspace cancels a pending composition; left Alt/Ctrl/Meta shortcuts are forwarded unchanged. Right Alt acts as AltGr.

## Builds and signing

GitHub Actions tests the composition engine, runs Android lint, builds an unsigned release, rejects any APK declaring uses-permissions or debuggable, signs with apksigner, verifies the signature/alignment and uploads the APK with checksum, permissions and certificate fingerprint. CI downloads Gradle 8.13 directly and verifies its official SHA-256; it does not execute the inherited wrapper scripts/JAR. Build dependencies are pinned by version, but transitive checksum verification and reproducible builds are not yet established.

Without secrets, the CI artifact is **ErgoL-clean-test.apk**, signed by a fresh ephemeral key per run. It is installable but updating it requires uninstalling the earlier test APK.

For persistent updates, generate a private key on your own machine (Java 17 and GitHub CLI required), use a strong password, and keep an encrypted backup:

```sh
keytool -genkeypair -storetype PKCS12 -keystore ergol-signing.p12 -alias ergol -keyalg RSA -keysize 3072 -validity 10000 -dname "CN=ErgoL Hardware Clean"
base64 < ergol-signing.p12 | tr -d '\n' | gh secret set ANDROID_KEYSTORE_B64
gh secret set ANDROID_KEYSTORE_PASSWORD
```

Run in your fork's local clone, or pass `--repo saumontruite81-sudo/ErgoLHardwareInput` to both secret commands. Enter the same keystore password. Never commit the key/password. Only master and release tags use the persistent key. Increment versionCode/versionName before publishing new versions. Pushing a tag such as `v1.1.0` creates a GitHub Release only after the signed build and verification succeed; tags without a persistent key fail.

To build locally use a trusted Gradle 8.13 distribution with JDK 17 and Android SDK 36/build-tools 36.0.0: `gradle :app:testReleaseUnitTest :app:lintRelease :app:assembleRelease`. The output is unsigned until signed with your own key.

## Limitations

Unit tests are not device integration tests. Physical keyboard events, browser compatibility, complete layout fidelity and BOOX behavior still need verification. Use a normal Android keyboard for touch input. No claim of independent full security audit or reproducible binary.
