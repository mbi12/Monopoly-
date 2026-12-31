# Monopoly Classic

A self-contained, classic Monopoly-style board game for phones and desktops. The entire game is contained in `index.html` using vanilla HTML, CSS, and JavaScript—no build step, packages, external images, fonts, audio files, or network connection are required.

## Run

Open `index.html` in a modern browser. The game works offline after the file is available. No web hosting, PWA files, accounts, or online services are required.

## Play

Choose **2, 3, or 4 players**, then choose **Computer opponents** or **Pass & play**. The classic car, top hat, boot, and thimble tokens are drawn locally as inline SVG.

- Everyone starts with **$1,500**. Pass or land on **GO** to collect **$200**.
- Roll two dice around the traditional **40-space board**. Doubles grant another roll; three doubles send you to Jail.
- Buy streets, railroads, and utilities. Complete a color group to double its base rent.
- Build evenly across a color group, up to four houses and then a hotel. Tap any space for its property card and rent table.
- Collect rent, pay taxes into the **Free Parking pot**, and collect the pot by landing on Free Parking.
- Draw **Chance** and **Community Chest** cards for movement, money, repairs, and Get Out of Jail Free cards.
- Escape Jail by paying **$50**, using a jail card, or rolling doubles.
- Manage buildings, mortgages, and property sales from **Manage properties**. If you cannot pay a debt, raise money before declaring bankruptcy. The last player remaining wins.

The layout targets a 360 px CSS portrait viewport, safe-area insets, reduced-motion preferences, and a landscape rotation tip. Sound uses short synthesized Web Audio cues and never autoplays. Haptics are off by default and only call `navigator.vibrate` after explicit opt-in. Stable game states autosave to `localStorage`; use **Resume saved match** on the start screen to continue.

## Offline Android APK

The `android/` project packages the same `index.html` into an installable Android app. The APK embeds the game in its assets and does **not** request internet permission, so it plays without WiFi or mobile data after installation.

Download **Monopoly-Classic-2.0.apk** from the [GitHub release](https://github.com/mbi12/Monopoly-/releases/tag/v2.0.0). On your phone, open the downloaded APK from Files or Downloads and allow installation from unknown sources if Android asks. The workflow produces a directly installable, debug-signed APK; it is not a Play Store submission.

The included GitHub Actions workflow builds the APK, verifies the archive and embedded game, checks that internet permission is absent, and publishes the release asset. No web app, PWA, account, or online service is needed to play the installed game.

## Mobile and offline notes

The board uses an 11×11 grid with the traditional property colors and names. All artwork and sound are generated locally; there are no external runtime dependencies.

For the Android target, test the final file at 360 px portrait width, including safe areas, rapid taps, dialogs, Sound/Haptics settings, autosave/resume, and offline launch.
