# JavaFX Personal Identity Calculator

> This project is a JavaFX-based calculator application that doubles as a digital student ID card. This project is a part of a university course work (CSE 331s, 339s, 231s) @ Ain Shams University, Computer and Systems Engineering Department.

## Overview
This project is a JavaFX-based calculator application that doubles as a digital student ID card. It implements a production-ready calculator UI and behavior, plus identity information (name, student ID, profile photo). This README serves as the Documentation & Analysis Report required for the deliverables.

![running-app-v1.0.jpg](docs/screenshots/running-app-v1.0.jpg)

---

## Features Implemented
- Calculator core:
  - Digits 0–9
  - Decimal point `.`
  - Basic operations: addition (`+`), subtraction (`-`), multiplication (`*`), division (`/`)
  - `=` equals to compute result
  - `C` clear
  - Backspace (`⌫`) to delete last character
  - Continuous operations (e.g., `2 + 3 + 4`)
  - Error handling for invalid input and division by zero
  - Result formatting (no unnecessary trailing `.0`, scientific notation for very large numbers)
  - Display length guard to prevent overflow
  - Keyboard support: digits, operators, Enter for `=`, `c` for clear

- Identity pane:
  - Full name displayed in readable font
  - Student ID displayed
  - Profile photo loaded from `src/main/resources/assets/images/profile.png`

- Packaging:
  - Runnable JAR produced via `mvn clean package`
  - Portable Windows app-image and Windows installer created using `jpackage`

---

## Project Structure
```
src/main/java/com/mena/idcalculator/
  MainApp.java
  controller/CalculatorController.java
  model/CalculatorModel.java
  ui/IdentityPane.java
  ui/CalculatorPane.java
src/main/resources/assets/images/profile.png
pom.xml
README.md
```

---

## Technical Requirements
- JDK 17 or higher (tested with JDK 17 and JDK 21+); `jpackage` available in the JDK distribution
- JavaFX SDK matching your JDK (download JavaFX SDK or use `javafx-jmods` for `--module-path` with `jpackage`)
- On Windows: WiX Toolset installed and added to `PATH` to create installer `.exe`/`.msi` with `jpackage --type exe` (WiX not required for `--type app-image`)

---

## Developer: Run and Build (Development)
Build and run inside IDE or with Maven (recommended for development):

```powershell
mvn clean javafx:run
```

Notes: A plain JAR requires a compatible Java runtime and platform-specific JavaFX modules available at runtime. For end-users, prefer `jpackage` to bundle a runtime.

---

## Packaging Steps (JAR, App-Image, Installer)

### 1) Executable JAR
- Command:

```powershell
mvn clean package
```
- Output: `target/idcalculator-1.0.jar`
- Run with JavaFX module path as shown above.

### 2) Portable App-Image (no installer, recommended for portability on Windows)
Produces a runnable application folder that includes a runtime image (no installation step). Example command used in this project (replace paths accordingly):

```powershell
set PATH_TO_FX="C:\Program Files\Java\javafx-jmods-25.0.1"
# Build jar first
mvn clean package

jpackage `
  --name IDCalculator `
  --app-version 1.0 `
  --type app-image `
  --input target `
  --main-jar idcalculator-1.0.jar `
  --main-class com.mena.idcalculator.MainApp `
  --icon src\main\resources\assets\images\profile.ico `
  --module-path %PATH_TO_FX% `
  --add-modules javafx.controls `
  --dest dist
```
- Output: `dist\IDCalculator` folder containing executable and bundled runtime.

### 3) Windows Installer (EXE) using `jpackage` + WiX
- WiX Toolset must be installed and on `PATH` for `--type exe` or `--type msi`.
- Converted PNG icon to `.ico` (Windows installers prefer `.ico`).

- The `jpackage` command that produced a Windows installer:

```powershell
set PATH_TO_FX="C:\Program Files\Java\javafx-jmods-25.0.1"
mvn clean package

jpackage `
  --name IDCalculator `
  --app-version 1.0 `
  --type exe `
  --input target `
  --dest dist `
  --main-jar idcalculator-1.0.jar `
  --main-class com.mena.idcalculator.MainApp `
  --icon src\main\resources\assets\images\profile.ico `
  --module-path %PATH_TO_FX% `
  --add-modules javafx.controls `
  --win-shortcut `
  --win-menu
```
- Output: `dist\IDCalculator-1.0.exe` (or similarly named installer).

Notes: If you see `Can not find WiX tools. Download WiX 3.0 or later` then install WiX and add its `bin` directory to your system `PATH` (e.g. `C:\Program Files (x86)\WiX Toolset v3.11\bin`). After installing WiX, re-run `jpackage`.

---

## Packaging Observations & Troubleshooting
- Icon: For Windows installers, prefer `.ico` for `--icon`.
- WiX: Required for Windows installer creation. If missing, `jpackage` will report `Can not find WiX tools` and `Invalid or unsupported type: [exe]`.
- JavaFX modules: When using `jpackage`, use either `javafx-jmods` with `--module-path` or reference the JavaFX SDK `lib` folder.

---

## Comparison: JAR vs EXE (Analysis)

- Performance:
  - JAR: Startup time depends on the host JVM and module-path setup; if Java and JavaFX are already installed, startup can be fast. Cold start on a machine without Java will fail.
  - EXE (jpackage with bundled runtime): Startup is usually consistent and often ***faster*** on machines without Java because a tailored runtime is bundled (especially when using `jlink`).

- Compatibility:
  - JAR: Cross-platform in principle but requires correct platform-specific JavaFX libraries and a compatible JVM. Easier to distribute to developers.
  - EXE: Windows-specific binary/installer. ***End-users do not need to install Java separately when runtime is bundled***.

- Portability:
  - JAR: ***More portable across OSes*** (single artifact for different OSes if not bundling native modules). However, JavaFX native modules differ by OS.
  - EXE: Not portable (Windows only). For cross-platform native installers create separate packages for macOS and Linux.

- Recommendation:
  - Provide both: a runnable JAR for advanced users and an EXE or app-image for end-users on Windows.

---

## Developer Notes
- Code is written following MVC: model, controller, and UI components exist in `com.mena.idcalculator.model`, `.controller`, and `.ui` packages.
- To modify identity details, edit `IdentityPane.java` or replace the `profile.png` in `src/main/resources/assets/images`.
- To change application metadata used by `jpackage` (name, version, icon), update the commands shown earlier or add relevant Maven plugin configuration.
