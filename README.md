# Games

Ad-free, permission-free games for Android. No internet access, no accounts, no tracking.

Opening the app shows a game picker. Back from inside a game returns to the picker (games save automatically).

## Games

**Sudoku** (`app/src/main/assets/sudoku/`)
- Five difficulties (Easy → Nightmare), graded by the solving techniques each puzzle needs; every puzzle has exactly one solution
- Undo, Erase, Notes, Auto Notes, unlimited Hints, mistake counter, timer, statistics, dark/light theme

**Squish** (`app/src/main/assets/squish/`)
- Soft-body physics merge game: pick a numbered blob from the tray, drag to aim, release to fling it into the box
- Two blobs with the same number squish into one worth double; game ends if a blob stays over the rim
- Score and best score, sound and vibration toggles, auto-saved game

## Adding a game

1. Put the game in `app/src/main/assets/<folder>/index.html` (one self-contained page).
2. Add one entry to the `GAMES` array at the top of the script in `app/src/main/assets/index.html`.
3. Optional hooks the wrapper calls: `window.handleBack()` (return `true` if the game handled Back) and `window.onAppPause()` (save state). `Android.haptic(0|1|2)` and `Android.setBars(isLight)` are available to pages.
4. Prefix any `localStorage` keys with the game's name; all games share one storage.

The Java side is a thin WebView wrapper. Pushing to `main` builds a signed APK via GitHub Actions and attaches it to a release.
The application ID stays `com.dave.sudoku` so the new build installs over the old Sudoku app and keeps its saves.
