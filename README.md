# Sudoku

Ad-free, permission-free Sudoku for Android. No internet access, no accounts, no tracking.

- Five difficulties (Easy → Nightmare), graded by the solving techniques each puzzle needs; every puzzle has exactly one solution
- Undo, Erase, Notes, Auto Notes (fills every cell's candidates), unlimited Hints
- Mistake counter (3-mistake limit can be turned off), timer, pause, statistics with best times
- Cell-first or number-first input, dark/light theme, auto-saved progress

The whole game lives in `app/src/main/assets/index.html`; the Java side is a thin WebView wrapper.
Pushing to `main` builds a signed APK via GitHub Actions and attaches it to a release.
