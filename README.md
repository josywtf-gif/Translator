# Translator

Android companion app for translating APK interfaces into Russian without modifying the original APK or its signing certificate.

## Approach

Translator does **not** rebuild or re-sign third-party APKs. Android APK signatures cover the package contents, so changing resources would invalidate the original signature. Instead, the planned translation mode uses an explicitly enabled Android Accessibility Service and accessibility overlays to display translated text above supported UI elements.

## Current status

Initial Android project scaffold. APK selection and accessibility-based translation are being developed in stages.

## Safety and compatibility

- Original APK files are read-only and are never patched.
- No signature bypass, integrity-check bypass, root access, or protection removal.
- Accessibility access is opt-in and explained to the user.
- Some custom-rendered text, games, secure windows, and image-based text cannot be translated by ordinary accessibility APIs.

## Build

Open the project in Android Studio or run:

```bash
gradle :app:assembleDebug
```
