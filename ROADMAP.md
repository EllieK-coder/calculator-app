# Calculator App Roadmap

Learning Android by building a simple calculator step by step.
Each milestone leaves the app in a working state.

Stack: Java + XML layouts in Android Studio

---

## Stage 1: Setup and screens

### 1. Project setup ✅
- [x] Install Android Studio
- [x] New project from the **Empty Views Activity** template, language **Java**
- [x] Enable virtualization (AMD SVM) and create an emulator
- [x] GitHub repo, `.gitignore` and `.gitattributes`

**I learned:** Views vs Compose templates, Java vs Kotlin activities, Gradle sync, Device Manager, BIOS virtualization, Git remotes and tracking branches

### 2. Two activities ✅
- [x] `IntroActivity` and `MainActivity` (both in Java)
- [x] `IntroActivity` is the launcher in `AndroidManifest.xml`
- [x] Only one `MAIN` / `LAUNCHER` intent-filter

**I learned:** what an activity is (Java class + XML layout), the manifest, intent-filters, `android:exported`

### 3. Intro screen ✅
- [x] Vertical `LinearLayout` (keeping the `main` id)
- [x] TextViews: university, programme, course, name, student ID
- [x] `btn_start` button
- [x] All text in `strings.xml`
- [x] Start button opens the calculator with an explicit `Intent`
- [x] Decide what Back does (`finish()` after opening the calculator)
- [x] Fix the insets listener so it doesn't overwrite the XML padding (both activities)

**I learned:** LinearLayout, `orientation` / `gravity` values, `strings.xml`, `@+id/`, `findViewById`, "cannot find symbol" and "resource not found" errors, `Intent`, `startActivity`

### 4. Calculator layout ✅
- [x] Display `TextView`, right-aligned (`end|center_vertical`)
- [x] Row 1: `CE`, `+/-`, `C`, `÷`
- [x] Rows 2–5: digits, `× − +`, `0` (double width), `.`, `=`
- [x] Equal-sized buttons using `layout_weight` + `0dp`
- [x] Text size and margins through a shared `CalcButton` style
- [x] All labels in `strings.xml`
- [x] Display fits at least 10 digits
- [x] Looks right in portrait

**I learned:** nested LinearLayouts, `layout_weight`, `0dp` along the parent's orientation, `gravity` combinations, `sp` vs `dp`, styles in `themes.xml`, overriding a style attribute, why `tools:ignore="all"` hides real problems

---

## Stage 2: Calculator logic

### 5. Calculator engine 🟡 next
- [ ] Plain Java class with no Android imports (`CalculatorEngine`)
- [ ] Holds the current entry, the stored value and the pending operator
- [ ] Step-by-step evaluation (like a desk calculator)
- [ ] Unit tests in `app/src/test`

**I will learn:** separating logic from UI, JUnit tests

### 6. Connect the buttons
- [ ] One shared `onClick` for all buttons (the course's pattern)
- [ ] Digits and `.` build the entry
- [ ] Operators and `=` call the engine
- [ ] The display updates after every press

**I will learn:** handling many buttons cleanly, `v.getId()`, keeping the UI in sync with state

### 7. Edge cases and polish
- [ ] `CE` clears only the current entry (optional `C` clears everything)
- [ ] `+/-` on `0`, on an empty display and on a result
- [ ] Only one `.` per number, no leading zeros
- [ ] Two operators in a row, `=` with nothing entered
- [ ] Divide by zero shows an error and doesn't crash
- [ ] Max 10 digits of input
- [ ] Results that don't fit: round decimals, overflow error for big numbers
- [ ] `5.0` shows as `5`, floating-point noise hidden (`0.1 + 0.2`)
- [ ] Survives screen rotation (`onSaveInstanceState`)

**I will learn:** defensive input handling, `BigDecimal` / number formatting, the activity lifecycle

---

## Stage 3: Bonus

### 8. Background music
- [ ] Royalty-free track in `res/raw/` (source credited)
- [ ] `MediaPlayer` plays on the intro screen, looping
- [ ] Pause in `onPause`, resume in `onResume`, release in `onDestroy`
- [ ] No double playback after rotation
- [ ] Mute / unmute button

**I will learn:** `MediaPlayer`, raw resources, lifecycle callbacks

### 9. Extras (pick one or two)
- [ ] History of past calculations
- [ ] Button click sounds (`SoundPool`)
- [ ] Dark theme
- [ ] Landscape layout

---

## Submission
- [ ] Test on a real phone
- [ ] Clean up code and comments
- [ ] Screenshots in the README
- [ ] Upload to open eClass
- [ ] Make the repo public after grading

## Git habits
- One feature = one commit, e.g. `feat: add intro screen layout`
- Prefixes: `feat:`, `fix:`, `style:`, `refactor:`, `docs:`, `test:`
- `git pull` before starting, `git push` after finishing
- Tag milestones: `git tag v0.1.0` after milestone 3, `v0.2.0` after milestone 4, …
