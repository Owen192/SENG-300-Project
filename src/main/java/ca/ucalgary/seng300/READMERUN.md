# SENG 300 - Online Multiplayer Game Platform

A software engineering project building an online multiplayer game platform.

---

## Team Information

**Tutorial Section:** T08

### Sub-Teams

| Sub-Team | Lead | Members |
|---|---|---|
| Platform Core | Owen Hilton | Sanmeet Braich, Weikai Chen, Anh Nguyen |
| Client/UI | Aanya Ahmed | Rebecca Glover, Cj Obi, Heeyoun Han |
| Rules & Validation | Sajan Johal | Hoang Khoi Nguyen, Jonathan Hooi |
| Quality & Testing | Jordan Tran | Shubhangi Babu, Jaspreet Sandhu |
| Integration & Release | Justin Ma | Anh Tuan Vo, Dai Toan Dang |

---

## Prerequisites

- **JDK 17+**
- **IntelliJ IDEA / VSCode**
- **Git**

---

## Build Instructions

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd <repository-folder>
   ```
2. **Open in IntelliJ IDEA/VSCode**
   - Select *File > Open* and navigate to the cloned folder.
3. **Build the project**
   - Select *Build > Build Project*

---

## Run Instructions

### Option A - Run in IntelliJ (recommended)

1. Open the Maven tool window
2. Expand:
   Project
   -> Plugins
   -> javafx
3. Double-click:
   javafx:run

A JavaFX window should open.


### Option B - Run from the Terminal (Maven Wrapper)

This project uses the Maven Wrapper.
You do not need to install Maven.

Windows (PowerShell):

```
.\mvnw.cmd javafx:run
```

macOS or Linux:

```
./mvnw javafx:run
```

First run note:
The first run may take one to two minutes while dependencies download. This is normal.

---

## Project Structure (Draft)

```
/
|__ src/             # Source code
|__ test/            # Test classes
|__ docs/            # Design and planning documents
|__ README.md
```

> Brief descriptions of top-level directories will be updated as the project evolves.

---

## Versioning

This project uses semantic versioning (vMAJOR.MINOR.PATCH). See the Integration & Release Planning Document for details.

>For example: V1.2.30

---

## Current State

**Iteration 1 (Design):** Design artifacts completed. No implementation yet.

> This section will be updated each iteration.

---

## Sub-Team Responsibilities

| Sub-Team | Responsibilities |
|---|---|
| Platform Core | Identity management, game registry, competition system, and SQLite persistence |
| Client/UI | Login/signup, lobby, game info screen, leaderboard dashboard, and admin console |
| Rules & Validation | Score validation per game (score, userID, gameID) integrated into the competition system |
| Quality & Testing | End-to-end test planning: Register - Login - Select Game - Score - Leaderboard updates |
| Integration & Release | Branching/merging workflow, peer review process, and versioning management |
