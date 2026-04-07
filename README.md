# TuneBox

A console-based jukebox application written in Kotlin. Load a playlist from a text file, browse songs, and manage a queue — all from the terminal.

## Features

- **File-based playlist** — reads songs from `songs.txt` (title, artist, duration per line)
- **Menu-driven interface** — list songs, add to queue, play next, view queue
- **OOP design** — `Song` and `Jukebox` classes with clean separation of concerns
- **Persistent song library** — loaded once from disk, managed in memory

## How to Run

**Option A — IntelliJ IDEA (recommended):**
1. Open this project in IntelliJ
2. Ensure `songs.txt` is at the project root
3. Run `src/main/kotlin/Main.kt`

**Option B — Kotlin CLI:**
```cmd
mkdir build 2>NUL
kotlinc src\main\kotlin\*.kt -include-runtime -d build\TuneBox.jar
java -jar build\TuneBox.jar
```

## Project Structure

```
src/main/kotlin/
├── Main.kt       # Entry point and menu loop
├── Jukebox.kt    # Jukebox queue and playback logic
└── Song.kt       # Song data class
```

## Tech Stack

- Kotlin
- JVM (console application)

## Author

**Taylor Bethke** — [GitHub (@TheSixEyes)](https://github.com/TheSixEyes)
