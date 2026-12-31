# Mochi Lane

An original, cozy café-and-bakery board game for phones and desktops. The entire game is contained in `index.html` using vanilla HTML, CSS, and JavaScript—no build step, packages, external images, fonts, audio files, or network connection are required.

## Run

Open `index.html` in a modern browser, or host that single file as a static site. The game works offline after the file is available. No PWA files or online services are required.

## Play

Choose **1P vs Cute Bot**, **2P Pass & Play**, **3P Pass & Play**, or **4P Pass & Play**. Bunny, Cat, Frog, and Bear are inline SVG mascots.

- Everyone starts with **1,000 coins**. Pass or land on **Bakery Gate / START** to collect **200 coins**.
- Roll two dice and hop around the original **20-tile** board. Doubles grant another roll; three doubles send you to the Time-Out Tea Room.
- Buy shops in six color pairs. Own both active shops in a pair to double its base rent, and upgrade a shop with up to **three stars**.
- Sugar Tax and Sprinkle Fee fill the Picnic pot. Land on **Free Picnic** to collect it.
- Sweet Surprise and Town Mail provide original event cards, including movement, payments, pot collections, and Get Out of Time-Out Free cards.
- Escape Time-Out by paying **50 coins**, rolling doubles, or using a held escape card. After three failed attempts, the fine is paid automatically if possible.
- If you cannot pay a debt, use **Sell Upgrades / Shops** to raise coins. Bankruptcy transfers property to the creditor when applicable; the last active mascot wins. **Play Again** starts a fresh match.

Tap any tile for a bottom-sheet rent and ownership inspection. The **Shop bag** provides upgrades, selling, mortgaging, and unmortgaging. **Settings** includes Sound, Haptics, 1×/2× Speed, How to Play, and Restart.

Sound uses short synthesized Web Audio cues and never autoplays. Haptics are off by default and only call `navigator.vibrate` after explicit opt-in. Stable game states autosave to `localStorage`; use **Resume Match** on the start screen to continue.

## Offline Android APK

The `android/` project packages the same `index.html` into an installable Android app. The APK embeds the game in its assets and does **not** request internet permission, so it plays without WiFi or mobile data after installation.

Download **Mochi-Lane-1.0.apk** from the [GitHub release](https://github.com/mbi12/Monopoly-/releases/tag/v1.0.0). On your Huawei phone, open the downloaded APK from Files or Downloads and allow installation from unknown sources if Android asks. The workflow produces a directly installable, debug-signed APK; it is not a Play Store submission.

The included GitHub Actions workflow builds the APK and publishes the release asset. No web app, PWA, account, or online service is needed to play the installed game.

## Mobile and offline notes

The layout targets a 360 px CSS portrait viewport, safe-area insets, 44 px minimum touch controls, reduced-motion preferences, and a landscape “Rotate to Portrait” tip. It includes `viewport-fit=cover` and `100vh`/`100dvh` fallbacks. All artwork and sound are generated locally; there are no external runtime dependencies.

For the Huawei P40 / EMUI 12 target, test the final file in Chromium at 360 px portrait width, including safe areas, rapid taps, dialogs, Sound/Haptics settings, autosave/resume, and offline launch.
