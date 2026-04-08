# Chor-Police

A **four-player desktop party game** inspired by the classic South Asian **Chor–Police** (thief and police) style game. Players take hidden roles—**Police**, **Thief** (**Chor**), **Dakat** (bandit), and **Daroga** (inspector)—draw blind from mystery boxes, then the officer hunts the thief while everyone competes for the highest score.

Built with **Java 17** and **JavaFX**, with a small **Eclipse** project under `SBB/` and a packaged **`ChorPolice.jar`** at the repository root for distribution.

---

## Features

- **Local multiplayer** for exactly four players (custom names).
- **Secret role draft**: each turn, roles are shuffled behind four boxes; players pick in a random order without knowing who has what.
- **Police chase**: after roles are taken, the player who drew **Police** must guess which box hides the **Thief**—right or wrong guess changes scores.
- **Scoring** with different payouts for roles (including bonuses for **Dakat** and **Daroga** when revealed during the draft).
- **Configurable rounds**: 5, 10, or 15 turns (from **Settings**).
- **Audio**: looping background music plus UI click sounds (each can be adjusted in settings).
- **Results screen**: final leaderboard, winner highlighting (including ties), **Play again** or **Home**.

---

## How to play

1. **Start** from the home screen and choose **Play**.
2. Enter **four player names** and continue to the playground.
3. Each **turn**:
   - Tap **Start** to begin. Four boxes appear as **?**.
   - In turn, each player **chooses one box**. That assigns their hidden role for the round.
   - When everyone has picked, the **Police** player must **find the Thief** by selecting the correct box among the four.
   - Scores update; after a short pause you can start the **next turn** until you finish the match.
4. Open **Settings** anytime from the home screen to change **number of turns**, **background music**, and **UI sound** behavior.
5. At the end, review placements on the **ending** screen, then return **Home** or **Play again** (scores and session state reset appropriately).

---

## Tech stack

| Area | Technology |
|------|------------|
| Language | Java **17** |
| UI | **JavaFX** (FXML layouts, CSS styling) |
| Modules | `javafx.controls`, `javafx.fxml`, `javafx.graphics`, `javafx.base`, `javafx.media` |
| Build / IDE | **Eclipse** with JavaFX support (`build.fxbuild`, `.classpath`) |

The Java module name in source is **`SBB`** (see `SBB/src/module-info.java`); the application package is **`application`**.

---

## Repository layout

```
Chor-Police/
├── ChorPolice.jar          # Packaged game (run with a Java + JavaFX 17+ setup)
├── README.md
└── SBB/                    # Eclipse JavaFX project
    ├── src/
    │   ├── module-info.java
    │   ├── application/    # Controllers, FXML, audio, icon
    │   ├── CSS/            # Stylesheets per screen
    │   └── Images/         # Background assets
    ├── bin/                # Compiled output (when built in Eclipse)
    ├── build.fxbuild
    ├── .classpath
    └── .project
```

---

## Prerequisites

- **JDK 17** (or newer, if you align JavaFX and module settings accordingly).
- **JavaFX SDK** matching your JDK, on the **module path** when running modular JavaFX apps from the command line.
- For the **Eclipse** workflow: an Eclipse distribution with **JavaFX** / e(fx)clipse tooling and a configured **JavaFX user library** (as referenced in `SBB/.classpath`).

---

## Build and run from source (Eclipse)

1. Import **`SBB`** as an existing project ( **File → Import → General → Existing Projects into Workspace** ).
2. Ensure the **JavaFX** library and **JavaSE-17** JRE are configured like `.classpath`.
3. Run **`application.Main`** as a Java application. The first screen loads **`Home.fxml`**.

---

## Running `ChorPolice.jar`

JavaFX is not bundled in the JDK the way Swing is; running a JavaFX **jar** usually requires passing **`--module-path`** to your JavaFX `lib` folder and **`--add-modules`** (or an equivalent launcher). Exact flags depend on how the jar was built.

If double-clicking does not start the app, run it from a terminal with your JavaFX modules on the path, for example (adjust paths to your install):

```bash
java --module-path "PATH_TO_JAVAFX_LIB" --add-modules javafx.controls,javafx.fxml,javafx.media -jar ChorPolice.jar
```

If the jar’s **Main-Class** or **module** metadata differs, follow the packaging notes from whoever built the jar or repackage from Eclipse using **`build.fxbuild`**.

---

## Main classes and screens

| Class | Role |
|--------|------|
| `Main` | Application entry, background music, global settings (`turn`, `sound`, `keypad`), `initi()` session reset |
| `homeController` | Home: Play, Settings, Exit |
| `SampleController` | Player name entry → playground |
| `settingsController` | Turns, music, UI sound toggles |
| `playground1Controller` | Core game loop: draft, police guess, scoring, turns |
| `endingController` | Sorted results, winner label, Play again / Home |

---

## Credits

Chor-Police is a casual social deduction / party game rooted in a familiar **Chor–Police** format, implemented here as a polished **JavaFX** desktop experience.

---

## License

No license file is present in this repository. If you plan to share or reuse the project, add a `LICENSE` file that matches your intent.
