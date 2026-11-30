# Calculator App

A simple (non-scientific) Android calculator, built in Java with Android Studio as my
semester project for **Mobile Device Technology and Programming**
(MSc Computer Science and Applications, University of West Attica).

**Stack:** Java · Android Studio · XML layouts · Android SDK (min API 23)

## Current status
✅ **Stage 1: Setup and screens complete** (milestones 1–4)
🟢 Next: Stage 2, the calculator engine (milestone 5)

See the full plan in [ROADMAP.md](ROADMAP.md).

## Assignment requirements
- [x] Starts with an activity showing the student's details
- [ ] Digit buttons, the four basic operations and `=` (buttons in place, logic next)
- [ ] Extra buttons that work: `.`, `+/-`, `CE` (buttons in place, logic next)
- [x] Display with at least 10 positions
- [ ] Bonus: background music on the intro screen

## Features
- **Intro screen** with university, programme, course and student details, opened first
- **Start button** that opens the calculator; Back from the calculator closes the app
- **Calculator keypad:** 4×5 grid with digits, `+ − × ÷`, `=`, `.`, `+/-`, `CE`, `C`, and a double-width `0`
- **Right-aligned display** sized for at least 10 digits
- **Edge-to-edge safe:** content keeps its padding clear of the status and navigation bars
- _Calculation logic coming soon_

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
│   │   └── MainActivity.java      # the calculator screen
│   ├── res/
│   │   ├── layout/
│   │   │   ├── activity_intro.xml # intro screen layout
│   │   │   └── activity_main.xml  # calculator layout
│   │   └── values/
│   │       ├── strings.xml        # all UI text and button labels
│   │       └── themes.xml         # app theme + CalcButton style
│   └── AndroidManifest.xml        # IntroActivity is the launcher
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
- **Git from the terminal:** `remote`, tracking branches, `git rm`, `git rm --cached`, `.gitattributes` and GitHub's language stats

## Screenshots
_Coming soon_
