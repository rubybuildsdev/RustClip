<p align="center">
  <img src="docs/images/rustclip-512.png" alt="RustClip app icon" width="128">
</p>

<h1 align="center">RustClip</h1>

<p align="center">
  <b>Open-source, 100% local video editor for Android powered by Rust and Jetpack Compose.</b><br>
  No accounts, no cloud uploads, no ads — everything runs directly on your device.
</p>

<p align="center">
  <a href="https://github.com/rubybuildsdev/rustclip/releases"><img src="https://raw.githubusercontent.com/Kunzisoft/Github-badge/main/get-it-on-github.png" alt="Get it on GitHub" height="54"></a>
  <a href="https://apps.obtainium.imranr.dev/redirect?r=obtainium://add/https://github.com/rubybuildsdev/rustclip"><img src="https://raw.githubusercontent.com/ImranR98/Obtainium/main/assets/graphics/badge_obtainium.png" alt="Get it on Obtainium" height="54"></a>
</p>

<p align="center">
  <img alt="Rust engine" src="https://img.shields.io/badge/engine-Rust-orange?style=flat&logo=rust&logoColor=white">
  <img alt="Kotlin and Jetpack Compose" src="https://img.shields.io/badge/UI-Kotlin%20%C2%B7%20Jetpack%20Compose-7F52FF?style=flat&logo=kotlin&logoColor=white">
  <img alt="Minimum: Android 10 (API 29)" src="https://img.shields.io/badge/min-Android%2010%20%28API%2029%29-3DDC84?style=flat&logo=android&logoColor=white">
  <img alt="Target: Android 16 (API 36)" src="https://img.shields.io/badge/target-Android%2016%20%28API%2036%29-blue?style=flat">
  <img alt="License: AGPL-3.0-or-later" src="https://img.shields.io/badge/license-AGPL--3.0--or--later-blue?style=flat">
  <img alt="Status: beta" src="https://img.shields.io/badge/status-beta-lightgrey?style=flat">
</p>

<p align="center">
  <a href="#screenshots">Screenshots</a> ·
  <a href="#features">Features</a> ·
  <a href="#installation">Installation</a> ·
  <a href="#building-from-source">Building</a> ·
  <a href="#license--credits">License</a>
</p>

## Screenshots

<p align="center">
  <img src="docs/images/editor.png" alt="RustClip editor timeline, preview, and toolbars" width="240">
</p>

<table align="center">
  <tr>
    <td align="center"><img src="docs/images/home.png" alt="Home screen and tools" width="220"></td>
    <td align="center"><img src="docs/images/clip-tools.png" alt="Clip editing tools" width="220"></td>
    <td align="center"><img src="docs/images/export.png" alt="Export settings (480p to 4K, 24 to 60 fps, GIF, Photo)" width="220"></td>
  </tr>
  <tr>
    <td align="center"><sub>Home &amp; project tools</sub></td>
    <td align="center"><sub>Clip tools: split, speed, crop &amp; more</sub></td>
    <td align="center"><sub>Export: 480p–4K, 24–60 fps, GIF &amp; photo</sub></td>
  </tr>
  <tr>
    <td align="center"><img src="docs/images/filters.png" alt="80+ live-previewed filters" width="220"></td>
    <td align="center"><img src="docs/images/effects.png" alt="Video effects shelves" width="220"></td>
    <td align="center"><img src="docs/images/transitions.png" alt="Animated clip transitions" width="220"></td>
  </tr>
  <tr>
    <td align="center"><sub>80+ filters with live preview</sub></td>
    <td align="center"><sub>Video effects</sub></td>
    <td align="center"><sub>Animated transitions</sub></td>
  </tr>
  <tr>
    <td align="center"><img src="docs/images/text.png" alt="Text templates, fonts, styles and animations" width="220"></td>
    <td align="center"><img src="docs/images/stickers.png" alt="Stickers, labels and doodles" width="220"></td>
    <td align="center"><img src="docs/images/captions.png" alt="On-device auto captions" width="220"></td>
  </tr>
  <tr>
    <td align="center"><sub>Text templates, fonts &amp; animations</sub></td>
    <td align="center"><sub>Stickers &amp; labels</sub></td>
    <td align="center"><sub>On-device auto captions</sub></td>
  </tr>
</table>

## Features

RustClip is currently in **beta**.

| Area | Status |
|---|---|
| Projects from device videos/photos or Share intent; autosave, rename, duplicate, delete | ✅ |
| Multi-track timeline: trim, move, split, duplicate, replace, multi-select, undo/redo, pinch-to-zoom | ✅ |
| Speed & curves, freeze frame, reverse, volume & fades, crop, mask, chroma key, keyframes | ✅ |
| Overlays & layers with blend modes, opacity, transforms, and animations | ✅ |
| 80+ filters, adjustments (HSL, curves, color wheels), video/body effects, and transitions | ✅ |
| Text templates, 52 bundled fonts, styles, word art, bubbles, animations, and on-device TTS | ✅ |
| Stickers, labels, shapes, and freehand drawing | ✅ |
| On-device auto captions, typed captions, templates, and `.srt` import/export | ✅ |
| Sound effects, voiceover, extract audio, voice effects, noise reduction, and voice isolation | ✅ |
| Background removal (on-device ONNX model, downloaded once when requested) | ✅ |
| Aspect ratios, backgrounds, cover editor, AutoCut, and collage | ✅ |
| Export at 480p–4K, 24–60 fps, GIF, and still photo | ✅ |
| 4K import prompt (convert to 1080p or keep 4K with 1–100% proxy progress) & low-RAM tuning | ✅ |
| Music library, downloadable effects, and templates | ⬜ |
| Cloud storage, accounts, generative AI | 🚫 Local-only app |

<sub>✅ Available · ⬜ Planned · 🚫 Not planned</sub>

## Installation

- **Requirements**: Android 10 (API 29) or newer, `arm64-v8a` (64-bit ARM).
- Download the latest APK from [Releases](https://github.com/rubybuildsdev/rustclip/releases) or install via [Obtainium](https://apps.obtainium.imranr.dev/redirect?r=obtainium://add/https://github.com/rubybuildsdev/rustclip).
- Or install via ADB:
  ```bash
  adb install -r rustclip-0.0.4-beta.apk
  ```

## Building from Source

One Gradle command compiles the Rust engine with [cargo-ndk](https://github.com/bbqsrc/cargo-ndk), generates Kotlin bindings via UniFFI, and packages the APK. You can also trigger **Actions → Release → Run workflow** on GitHub to build an APK without local setup.

1. Ensure at least **10 GB** of free disk space and set `ANDROID_HOME` to your Android SDK.
2. Build FFmpeg and fetch `sherpa-onnx` once from `src/`:
   ```bash
   cd src
   scripts/ffmpeg-mobile.sh aarch64-linux-android
   scripts/sherpa-mobile.sh aarch64-linux-android
   eval "$(scripts/mobile-env.sh aarch64-linux-android)"
   ```
3. Build the release APK:
   ```bash
   cd crates/capcraft-android/android
   ./gradlew assembleRelease
   ```

<details>
  <summary>Build-time dependencies</summary>

- Linux, macOS, or Windows (WSL Ubuntu)
- `rustup` (installs the pinned toolchain in `src/rust-toolchain.toml`) + `rustup target add aarch64-linux-android`
- `cargo install cargo-ndk --version 4.1.2 --locked`
- Android SDK (API 37) and NDK `29.0.14206865`
- JDK 17 or newer
- `cmake`, `make`, `clang` (`libclang-dev`), `curl`

</details>

## License & Credits

Licensed under **[AGPL-3.0-or-later](LICENSE)**.

Built on [Concat](https://github.com/jub0t/concat)'s Rust video engine and forked from CapCraft. Credits to [jub0t](https://github.com/jub0t), the Concat contributors, and upstream CapCraft contributors. RustClip is not affiliated with, endorsed by, or connected to ByteDance or CapCut.
