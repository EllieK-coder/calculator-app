# Calculator App

A simple (non-scientific) Android calculator, built in Java with Android Studio as my
semester project for **Mobile Device Technology and Programming**
(MSc Computer Science and Applications, University of West Attica).

**Stack:** Java · Android Studio · XML layouts · Android SDK (min API 23)

## Current status
✅ **Stage 1: Setup and screens complete** (milestones 1–4)
🟡 **Stage 2: Calculator logic** in progress (milestones 5–6 done, **the calculator works**)
🟢 Next: edge cases and polish (milestone 7)

See the full plan in [ROADMAP.md](ROADMAP.md).

## Assignment requirements
- [x] Starts with an activity showing the student's details
- [x] Digit buttons, the four basic operations and `=`
- [x] Extra buttons that work: `.`, `+/-`, `CE`
- [x] Display with at least 10 positions
- [ ] Bonus: background music on the intro screen

## Features
- **Intro screen** with university, programme, course and student details, opened first
- **Start button** that opens the calculator; Back from the calculator closes the app
- **Calculator keypad:** 4×5 grid with digits, `+ − × ÷`, `=`, `.`, `+/-`, `CE`, `C`, and a double-width `0`
- **Right-aligned display** sized for at least 10 digits
- **Edge-to-edge safe:** content keeps its padding clear of the status and navigation bars
- **Calculator engine** (`CalculatorEngine`): step-by-step evaluation like a desk calculator, chained operations, `CE` / `C`, one `.` per number, `+/-`, operator swapping, and `5.0` shown as `5`
- **Unit tests** for the engine with JUnit 4
- **All 19 buttons wired** to the engine through one shared `onClick`, with the display updated after every press
- _Still to come: Error handling, 10-digit limit, keeping state on rotation (milestone 7)_

## Run the tests
Right-click `CalculatorEngineTest` → **Run**, or from the terminal:
```bash
./gradlew test
```

## Run it locally
1. Clone the repo
   ```bash
   git clone https://github.com/EllieK-coder/calculator-app.git
   ```
2. Open the folder in **Android Studio** and wait for the Gradle sync to finish
3. Create an emulator in **Device Manager** (or connect a phone with USB debugging on)
4. Press ▶ **Run**

> On Windows, the emulator needs CPU virtualization enabled in the BIOS
> (Intel VT-x / AMD SVM) and the **Windows Hypervisor Platform** feature turned on.

## Project structure
```
calculator-app/
├── app/src/main/
│   ├── java/com/example/calculator/
│   │   ├── IntroActivity.java     # opening screen with student details
│   │   ├── MainActivity.java      # calculator screen: buttons → engine → display
│   │   └── CalculatorEngine.java  # calculator logic, no Android code
│   ├── res/
│   │   ├── layout/
│   │   │   ├── activity_intro.xml # intro screen layout
│   │   │   └── activity_main.xml  # calculator layout
│   │   └── values/
│   │       ├── strings.xml        # all UI text and button labels
│   │       └── themes.xml         # app theme + CalcButton style
│   └── AndroidManifest.xml        # IntroActivity is the launcher
├── app/src/test/java/com/example/calculator/
│   └── CalculatorEngineTest.java  # JUnit tests for the engine
├── ROADMAP.md
└── README.md
```

## What I learned so far
- **Android Studio setup:** project templates (Views vs Compose), Java vs Kotlin activities, Gradle sync
- **Emulator:** Device Manager, enabling AMD SVM in the BIOS, Windows Hypervisor Platform
- **Activities and the manifest:** two activities, choosing the launcher with the `MAIN` / `LAUNCHER` intent-filter, `android:exported`
- **Layouts:** vertical `LinearLayout`, `gravity`, `padding` vs `margin`, `sp` vs `dp`
- **Resources:** every `@string/name` needs a matching entry in `strings.xml` (including `app_name`)
- **Connecting XML and Java:** ids with `@+id/`, `findViewById`, matching names exactly, and why "cannot find symbol" means a missing id
- **Navigation:** opening another activity with an explicit `Intent`, and `finish()` to control what Back does
- **Edge-to-edge insets:** saving the XML padding once and adding the system bar sizes, instead of overwriting it
- **Grids with weights:** `0dp` + `layout_weight` along the parent's orientation, weight `2` for a double-width key
- **Styles:** a shared `CalcButton` style in `themes.xml`, with per-button overrides
- **Attribute values:** `match_parent` / `wrap_content` only for sizes; weights are numbers, margins are `dp`, text sizes are `sp`
- **Separating logic from UI:** a plain Java class with no Android imports, so it can be tested on its own
- **Calculator state:** `currentEntry` (String), `storedValue`, `pendingOperator`, and the `startNewEntry` flag that separates "still typing" from "start the next number"
- **Step-by-step evaluation:** an operator first finishes the pending operation, so `9 − 4 × 2 = 10`
- **Java details:** `.equals()` vs `==` for Strings, `char` vs `String`, `switch`, casting `double` to `long`, why returning a `char` from a `double` method compiles but is wrong
- **JUnit 4:** `@Test`, `@Ignore`, `assertEquals(expected, actual)`, arrange / act / assert, `src/test` vs `src/androidTest`
- **Connecting UI to logic:** the activity implements `View.OnClickListener`, every button calls `setOnClickListener(this)`, and one `onClick(View v)` decides which engine method to call
- **Button ids in arrays:** looping over `R.id` arrays to set listeners, and using the array position as the digit with `(char) ('0' + i)`
- **Why `if / else if` instead of `switch`:** in current Android projects `R.id` values aren't compile-time constants
- **Single source of truth:** `updateDisplay()` is the only place the screen is written, so the display always matches the engine
- **Labels vs engine characters:** the `×` button sends `'*'`; anything outside `+ - * /` would silently fall to `default`
- **Git from the terminal:** `remote`, tracking branches, `git rm`, `git rm --cached`, `.gitattributes` and GitHub's language stats

## Screenshots
_Coming soon_
