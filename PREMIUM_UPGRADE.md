# Monopoly 3D 4.0 — premium offline upgrade

## Deliverables

- `index.html` — the complete self-contained game, including the embedded Three.js engine and procedurally generated artwork/audio.
- `android/` — the native Android WebView project. `embedGame` copies the current `index.html` into the APK at build time.
- `THIRD_PARTY_NOTICES.md` — third-party licensing information.
- This document — feature inventory, verification evidence, limitations, and installation instructions.

The game remains a real offline Android app, not a hosted PWA or web service. The APK does not request `android.permission.INTERNET`.

## Implemented features

### Board and gameplay

- Preserved the 40-space board, property positions, corners, tokens, financial rules, AI opponents, purchases, rent, building, mortgage, debt, Jail, cards, and save compatibility.
- Added a loading screen, cinematic main menu, Play/Continue flow, rules screen, game menu, and persistent settings.
- Added board/dice camera presets, corrected tile-focus camera directions, orbit/zoom/tap inspection, responsive safe-area layouts, and touch-size checks.
- Added versioned autosaves, legacy autosave migration, manual-save compatibility, save validation, and cancellation of stale animation callbacks.

### Graphics and animation

- High-resolution antialiased WebGL rendering with soft shadows and device-pixel-ratio rendering up to 2 in Auto/High modes.
- Generated reflection environment, ambient particles, board-edge lighting, animated fountain, token shadows, and board glow.
- Multi-axis dice motion with bounded impacts, token hops and landing settles, arcing Jail movement, purchase/building animation, particle bursts, camera shake, and floating money/result effects.
- Auto, High, and Performance render profiles. Performance lowers resolution and shadow detail only; antialiasing and shadows remain enabled.
- Render loop capped at 30 fps and shadow maps updated only for scene changes or active animation to reduce Android work without removing the visual effects.

### Audio and haptics

- Procedural Web Audio music with menu, game, event, victory, and defeat modes; synthesized dice, movement, purchase, rent, reward, Jail, upgrade, and result effects.
- Independent music, effects, and master volume controls, plus a working mute/unmute button. Audio pauses/resumes with the app lifecycle.
- Preference-aware haptics with intensity control. Android uses a native `Vibrator` bridge; browsers use the vibration API when available. Unsupported devices continue without haptics.

### Android shell and performance

- Native `MainActivity` loads `file:///android_asset/index.html` from the APK.
- Local-only navigation handling, DOM storage, hardware acceleration, WebView pause/resume, JavaScript cleanup, and native Back handling.
- Native vibration patterns for light, launch, impact, landing, success, reward, notification, victory, and defeat.
- No external scripts, images, fonts, audio files, CDNs, accounts, or runtime network requests.

## Verification report

The following checks were run against the current source or an instrumented copy of that same source:

| Check | Result |
| --- | --- |
| Embedded application JavaScript `node --check` | Pass |
| Android manifest XML parse | Pass |
| Gameplay logic: rent, building, mortgage, purchase, debt, save round trip | Pass, 0 errors |
| Save migration and compatibility: versioned autosave, legacy autosave, manual save, invalid-save fallback | Pass, 0 errors |
| AI simulation | Pass, 25 turns, 0 browser errors |
| Full animated roll/purchase/building flow | Pass, input locking and state changes verified |
| Visual and cancellation flow | Pass, stale callbacks cancelled, 0 browser errors |
| Production offline smoke test at 360×780, DPR 2 | Pass, `external []`, `errors []` |
| Menu/settings/native-Back/sound interaction pass | Pass, settings persisted, `external []`, `errors []` |
| Visual inspection | Menu, purchase dialog, building flow, and corrected tile orientation inspected |
| 360×780 responsive/touch audit | Pass: no overflow, 720×1560 canvas, visible controls at least 44×44 CSS px |

Software Chromium was used for automated browser checks. It is not a physical-phone performance benchmark. Android CI compiles the Java shell, checks the embedded script, verifies the APK archive and embedded HTML, and checks permissions.

## Limitations and remaining verification

- **Physical-phone installation, launch, touch input, WebGL performance, and native haptics have not been tested on a real Android device.** This must be completed before calling the APK device-verified.
- The CI APK is debug-signed, not a Play Store release.
- True screen-space ambient occlusion and depth of field are not implemented; the visual upgrade uses generated lighting, shadows, particles, and materials instead.
- Audio is procedurally synthesized rather than recorded music or sound effects.
- Saves are local to the app/browser storage. A JSON file fallback is available when browser storage is blocked.
- WebGL is required. A device without working WebView/WebGL support will show an error instead of a playable board.

## Build and install

### GitHub Actions

Pushes to `arena/efc84eb6-monopoly` run `.github/workflows/build-apk.yml`. The workflow checks JavaScript syntax, builds `assembleDebug`, verifies the ZIP, compares the embedded `assets/index.html` with the source, checks for external script/CDN loaders, and rejects Internet permission.

The packaged artifact is named `Monopoly-3D-4.0.apk`. To publish it as a release, manually dispatch the workflow with **Publish** enabled. Publishing is deliberately separate from the ordinary push build.

### Local build

Requirements: JDK 17, Android SDK 34, and Gradle 8.7.

```bash
cd android
gradle :app:assembleDebug --no-daemon
```

The debug APK is written to `android/app/build/outputs/apk/debug/app-debug.apk`.

### Install on Android

1. Copy `Monopoly-3D-4.0.apk` to the phone.
2. Open it from Files or Downloads and allow installation from unknown sources if Android asks.
3. Launch **Monopoly 3D**. The game and its engine are already embedded; WiFi and mobile data are not needed after installation.

## Android build and release status

The premium source is packaged as `Monopoly-3D-4.0.apk` by the workflow. Successful CI runs verify Java compilation, JavaScript syntax, the APK ZIP, exact embedded-HTML equality, external-script checks, and absence of Internet permission. The release asset is available from [Monopoly 3D 4.0 — Offline Android App](https://github.com/mbi12/Monopoly-/releases/tag/v4.0.0).

The APK is debug-signed and has **not** been physically tested on a phone. Use the limitations above when evaluating device performance and haptics. GitHub Actions run history is available in the [workflow runs](https://github.com/mbi12/Monopoly-/actions/workflows/build-apk.yml).
