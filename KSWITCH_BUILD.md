# KSWITCH signed Android preview

Use the `kswitch/development` branch and the KSWITCH Android Preview workflow. The application ID is `io.github.reiprata.kswitch`.

Repository Actions secrets required:

- `ANDROID_KEYSTORE_B64`: base64 of the private KSWITCH keystore, not the password.
- `ANDROID_KEY_ALIAS`: `kswitch`.
- `ANDROID_KEYSTORE_PASS`: the keystore and key password.
- `ANDROID_CERT_SHA256`: SHA-256 fingerprint of the signing certificate (64 hexadecimal characters).

Do not commit the keystore, base64 value or password. Keep a secure offline backup of the original keystore and its password. The workflow checks the pinned fingerprint and the APK package ID before uploading a signed artifact. A missing or incorrect secret fails the build rather than publishing a debug APK.

If workflows are disabled on a fork, the repository owner must enable Actions first. After enabling, run the workflow for `kswitch/development` or push a commit to that branch.

First device tests: install the signed APK, launch, complete setup, verify the new version dialog and theme, then test a legally owned game with the stock GPU driver and the bundled Lemon-Ade driver. Keep the original in-game saves backed up before further testing.
