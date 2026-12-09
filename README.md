# Via-Air 0.1 — experimental source prototype
Target: Motorola Edge 60 Pro. Not compiled or device-tested. Do not treat as production or security software.

## Build on GitHub
Extract ZIP and upload its contents (including hidden `.github` directory) to a repository root, preferably using Codespaces or git. In Actions select Build Android APK, Run workflow. After success download Via-Air-v0.1-debug artifact, extract app-debug.apk, install. GitHub downloads the official MediaPipe model at build time; app has no internet permission. Debug signing may change across builds.

## Setup
Open app, choose four distinct gesture symbols, register, enable Via-Air accessibility service in Android settings (sideloaded apps may require Allow restricted settings in app info), tap edge handle, Enable, grant camera permission, perform sequence. Red border until authenticated; green after. Point to move, pinch to tap, victory gesture with vertical movement to swipe. Disable or six seconds idle releases camera. Multiple or missing hands stop active session immediately. No camera files or network permission. Temporary frame buffers are necessary for vision and released after inference.

## Known gaps / release gates
This is an uncompiled first prototype. Passcode is selected using dropdowns, stored in private preferences (not encrypted); no enrollment replay, lockout or secure identity verification. Authentication is not a biometric; do not use for sensitive actions. Operator continuity is approximate, not guaranteed. CPU inference only; no NPU or battery measurements yet. No custom keyboard, radial dashboard, media/system shortcuts, dual hand zoom, or confirmation flow yet. Camera startup may consume the six-second timeout. Overlay and camera behavior, coordinate mapping, notification stop, rotation, memory and thermal behavior need device testing. UI is minimal native Android, not final premium design. No release publishing or stable signing yet. CI includes unit tests, lint and build; results not yet available. Do not enable in banking/password screens. Disable accessibility service to remove overlays.
