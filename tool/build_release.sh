#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/.."

# This script never uploads files. Signing material stays on the build machine.
if [[ -z "${DUEARC_KEY_PROPERTIES:-}" ]]; then
  if [[ -f android/key.properties ]]; then
    export DUEARC_KEY_PROPERTIES="$PWD/android/key.properties"
  else
    export DUEARC_KEY_PROPERTIES="$HOME/.config/duearc/signing/key.properties"
  fi
fi
if [[ ! -f "$DUEARC_KEY_PROPERTIES" ]]; then
  echo 'Set DUEARC_KEY_PROPERTIES to the absolute path of your signing properties.' >&2
  exit 1
fi
unset DUEARC_KEYSTORE
flutter pub get --enforce-lockfile
flutter analyze --no-pub
flutter test --no-pub --reporter expanded
flutter build apk --no-pub --release
mkdir -p build/release
cp build/app/outputs/flutter-apk/app-release.apk build/release/DueArc.apk
(
  cd build/release
  if command -v sha256sum >/dev/null; then
    sha256sum DueArc.apk > DueArc.apk.sha256
  else
    shasum -a 256 DueArc.apk > DueArc.apk.sha256
  fi
  cat DueArc.apk.sha256
)
