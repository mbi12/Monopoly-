# Monopoly 3D

A self-contained, offline 3D city-style Monopoly game for phones and desktops. The entire experience is contained in `index.html`: the game code, artwork, and Three.js rendering engine are embedded locally, with no CDN, packages, external images, fonts, audio files, or network connection required at runtime.

See [PREMIUM_UPGRADE.md](PREMIUM_UPGRADE.md) for the 4.0 feature inventory, verification report, limitations, and build/install instructions.

## Run

Open `index.html` in a modern browser with WebGL enabled. The 3D board renders locally and works offline after the file is available. No web hosting, PWA files, accounts, or online services are required.

## Play

You play against three computer opponents. The dark glass HUD shows your wallet, net worth, dice, position, property count, and the other players.

- Drag to orbit the 3D table, pinch or scroll to zoom, and tap a tile to inspect it.
- Roll two dice with a cinematic dice-tray animation, then watch the token hop tile by tile as the camera follows.
- Land with a glowing pulse, floating result label, and confetti; purchases and houses/hotels have their own construction animations.
- Roll two dice and move around the traditional 40-space board. Pass or land on **GO** to collect **$200**.
- Buy streets, railroads, and utilities. Complete a color group to double its base rent.
- Build evenly across a color group, up to four houses and then a hotel. Open **Assets** to build, sell buildings, mortgage, or redeem property.
- Collect rent, pay taxes into the **Free Parking** pool, and collect the pool by landing on Free Parking.
- Draw **Chance** and **Community Chest** cards for movement, money, repairs, and Jail.
- Escape Jail by paying **$50** or rolling doubles. If you cannot pay a debt, the game mortgages eligible property before bankruptcy.
- Use **Log** for game activity and the menu for settings, save, load, rules, and a fresh table. Saves use browser storage, with a JSON file fallback when storage is unavailable.

The layout includes a compact phone HUD, safe-area insets, 44 px touch targets, high-resolution antialiased 3D rendering, and a larger desktop board view. Camera moves keep the board framed during turns. Music and sound effects are synthesized locally and start only after a user interaction.

## Offline Android APK

The `android/` project packages the same `index.html` into an installable Android app. The APK embeds the game and the Three.js engine in its assets and does **not** request internet permission, so it plays without WiFi or mobile data after installation.

Download **Monopoly-3D-4.0.apk** from the [GitHub release](https://github.com/mbi12/Monopoly-/releases/tag/v4.0.0). On your phone, open the downloaded APK from Files or Downloads and allow installation from unknown sources if Android asks. The workflow produces a directly installable, debug-signed APK; it is not a Play Store submission. Physical-phone installation and performance testing are still required.

The included GitHub Actions workflow builds the APK, verifies the archive and embedded game, rejects external script tags and CDN loaders, checks that internet permission is absent, and publishes the release asset. No web app, PWA, account, or online service is needed to play the installed game.

## Mobile and offline notes

The 3D renderer requires WebGL, which is enabled on standard current Android phones. All board artwork, tokens, buildings, dice, and sound are generated locally. The embedded Three.js license is included in `index.html` and `THIRD_PARTY_NOTICES.md`.

For the Android target, test the final file at 360 px portrait width, including WebGL startup, orbit/zoom gestures, tile inspection, dice rolls, purchase/card dialogs, Assets, save/load, and offline launch.
