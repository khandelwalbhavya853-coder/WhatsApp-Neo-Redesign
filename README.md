# WhatsApp Neo — UI Redesign (Tech Fiesta Task 2)

A modern redesign of the **WhatsApp Chats** screen built natively in **Android Studio** using **Kotlin**, **Jetpack Compose**, and **Material 3**.

## Key Redesign Highlights
- **Dual Theme Engine (`Obsidian Dark` + `Mint Daylight`)**: 1-tap theme toggle in the top header.
- **Quick Access Strip**: Horizontal pinned favorites row with story rings, online dots, and status badges.
- **Interactive Filter Chips & Live Search**: Filter conversations by `All`, `Unread`, `Groups`, or `Tech OC`, plus an expandable search bar.
- **Card-Based Chat Rows**: Elevated rounded cards, custom voice-note waveform bars, `GROUP` chips, read receipts, and glowing unread counters.
- **Quick-Peek Chat Sheet**: Tap any chat or pinned contact to preview recent messages and send 1-tap instant replies.
- **Floating Capsule Bottom Dock**: Ergonomic floating navigation bar paired with a detached Compose FAB.

## Tech Stack
- **Language:** Kotlin
- **UI Toolkit:** Jetpack Compose & Material 3
- **Build System:** Gradle 9.7.1 / Android Gradle Plugin 9.3.3 (`compileSdk 36.1`, `minSdk 24`)

## Project Structure
- `app/src/main/java/com/example/whatsappredesign/MainActivity.kt` — App entry point & theme state
- `app/src/main/java/com/example/whatsappredesign/ui/WhatsAppRedesignScreen.kt` — Main UI components & `@Preview`s
- `app/src/main/java/com/example/whatsappredesign/model/ChatModels.kt` — Data models & sample conversations
- `app/src/main/java/com/example/whatsappredesign/ui/theme/` — Color palettes (`Color.kt`), typography (`Type.kt`), and `Theme.kt`
- `WhatsApp_UI_Redesign_Task2.pdf` — Before & After comparison and design breakdown

## How to Run
1. Clone or download this repository.
2. Open the `WhatsAppRedesign` folder in **Android Studio**.
3. Wait for Gradle sync to finish and click **Run ▶** on an Android emulator or physical device.
