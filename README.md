# ZenVeinMine

[![Build](https://github.com/zenstudios-dev/ZenVeinMine/actions/workflows/build.yml/badge.svg)](https://github.com/zenstudios-dev/ZenVeinMine/actions/workflows/build.yml) [![License](https://img.shields.io/badge/License-GPL--3.0-blue.svg)](LICENSE) [![Java](https://img.shields.io/badge/Java-21%2B-orange.svg)](https://adoptium.net/)

A lightweight, highly performant, configurable vein mining plugin for **Paper, Purpur, and Folia** Minecraft servers.

> **Status:** Phase 0 — Project Foundation (`0.1.0-SNAPSHOT`). Only the Gradle project scaffold, `ZenLib` runtime verification, and plugin lifecycle shell are implemented. Vein traversal and block-breaking mechanics are planned.

---

## Project Overview

ZenVeinMine allows players to mine connected blocks (such as ore veins or logs) in a single operation while strictly preserving Minecraft's native block-breaking semantics—including tool durability, Fortune and Silk Touch, drops, experience, protection plugins, and event cancellation. Its design prioritizes bounded iterative BFS/DFS traversal (never uncontrolled recursion), zero synchronous chunk loading during traversal, and strict Folia region-ownership safety.

---

## Feature Overview: Implemented vs. Planned

### Implemented (Phase 0 Foundation)

- Gradle 9.9.4 Kotlin DSL project targeting Java 21 bytecode and Paper 1.21 API (`paper-plugin.yml`).
- Required runtime dependency declaration on `ZenLib` (`load: BEFORE`, `required: true`, `join-classpath: true`) with startup API compatibility verification (`ZenVeinMinePlugin`).
- JUnit 5 test harness, Spotless formatting, `-Xlint:all -Werror`, and GitHub Actions CI workflow.

### Planned Functionality (Not Yet Implemented)

- **Bounded Iterative Traversal:** Mining connected blocks with configurable maximum blocks per operation, configurable traversal distance, configurable connectivity rules (face-adjacent vs. 26-neighbor diagonal), and strict loaded-chunk / region-ownership boundaries.
- **Filtering & Activation:** Block whitelists and blacklists, tool restrictions, world restrictions, optional sneak-to-activate behavior, individual player activation toggle preferences, permission-based mining limits, and configurable cooldowns.
- **Vanilla Mechanics & Costs:** Native Fortune and Silk Touch compatibility, accurate tool durability consumption (stopping cleanly when the tool breaks or hits a safety threshold), configurable hunger consumption, and optional economy costs.
- **Protection & Compatibility:** Full respect for block-break event cancellation and optional protection/custom-block integrations without synchronously loading unloaded chunks.

---

## Compatibility

### Minecraft & Server Platform Compatibility Matrix

ZenVeinMine targets **Minecraft 1.21 through 26.4.1** on **Paper, Purpur, and Folia** (wherever published server builds exist). Spigot and CraftBukkit are unsupported.

| Minecraft Version | Required Server Java | Paper | Purpur | Folia | Testing Status |
|---|---|---|---|---|---|
| 1.21 – 26.3 | Java 21 (1.21.x) / Java 25 (26.x) | Intended | Intended | Intended (where Folia builds exist) | Unverified on live servers |
| 26.4 | Java 25 | Experimental (alpha) | Experimental | Unavailable | Unverified on live servers |
| 26.4.1 (Primary Target) | Java 25 | Experimental (`26.4.1.build.93-beta`) | Experimental | Unavailable (latest Folia is `26.3`) | Unverified on live servers |

- `folia-supported: true` is **intentionally omitted** from `paper-plugin.yml` until region-bounded traversal and cross-region border handling are implemented and verified on live Folia servers.
- Single-JAR builds emit Java 21 bytecode (`--release 21`) compiled against `paper-api:1.21-R0.1-SNAPSHOT`.

### Java Requirements

- **Runtime:** Java 21 (Minecraft 1.21.x) or Java 25 (Minecraft 26.x)
- **Build Toolchain:** JDK 21 (default) or JDK 25 (`-PbuildJava=25`)

---

## Dependencies & Optional Integrations

- **Required Runtime Dependency:** **ZenLib** (`>= 0.1.0`, installed separately in `plugins/`).
- **Planned Optional Integrations (Not Yet Implemented):**
  - Protection plugins (WorldGuard and compatible claim plugins)
  - Custom block plugins (Nexo, ItemsAdder)
  - Economy providers via ZenLib (optional per-vein or per-block fees)
  - PlaceholderAPI (toggle state and remaining cooldown)

---

## Installation

> No releases have been published yet. To run the Phase 0 foundation snapshot:

1. Build `ZenLib` and `ZenVeinMine` from source.
2. Place both `ZenLib-0.1.0-SNAPSHOT.jar` and `ZenVeinMine-0.1.0-SNAPSHOT.jar` in your server's `plugins/` folder.
3. Start the server; ZenVeinMine will verify `ZenLib` availability and log startup.

---

## Configuration

No configuration files are generated in Phase 0. Future phases will introduce validated YAML configuration for block/tool rules, max block caps, traversal distance/connectivity, hunger/durability/economy costs, cooldowns, world restrictions, and localized MiniMessage templates.

---

## Commands and Permissions

No commands or permissions are implemented in Phase 0.

---

## Building from Source & Development Setup

ZenVeinMine resolves `ZenLib` automatically via a Gradle composite build when `ZenLib` is located at `../ZenLib`:

```bash
./gradlew clean check build --no-daemon
./gradlew clean check build --no-daemon -PbuildJava=25
```

Override the ZenLib path with `-PzenLibDir=/path/to/ZenLib`, or run `./gradlew publishToMavenLocal` in `ZenLib`.

Output artifact: `build/libs/ZenVeinMine-0.1.0-SNAPSHOT.jar`.

---

## Developer API

A public developer API (`com.zenstudios.zenveinmine.api`) for custom vein predicates and pre/post vein-mine events is **planned** for future phases. None is published in Phase 0.

---

## Development Roadmap

- **Phase 0 — Project Foundation & Documentation (Current):** Gradle Kotlin DSL scaffold, `ZenLib` dependency wiring, unit tests, CI workflow, and documentation.
- **Phase 1 — Iterative Traversal Engine & Safety Rules:** Pure-Java bounded iterative BFS traversal (max blocks, max distance, connectivity rules, visited tracking), unit tests verifying termination/bounds, and loaded-chunk + region-ownership guards.
- **Phase 2 — Block-Break Mechanics & Resource Costs:** Vanilla-compatible block breaking (Fortune, Silk Touch, drops, XP, durability, re-entrancy guard against recursive `BlockBreakEvent` loops), sneak activation, hunger costs, and cooldowns.
- **Phase 3 — Configuration, Preferences & Permissions:** Block/tool/world filters, permission-based block limits, per-player toggle persistence, and safe config reloads via ZenLib.
- **Phase 4 — External Integrations & Developer API:** Optional WorldGuard/protection hooks, economy costs, custom block adapters (Nexo/ItemsAdder), and public API events.
- **Phase 5 — Performance Profiling, Multi-Version & Folia Verification:** Allocation profiling in high-frequency `BlockBreakEvent` paths, region-boundary testing on Paper/Purpur/Folia across 1.21–26.4.1, and `1.0.0` release preparation.

---

## Known Limitations

- Phase 0 contains only the plugin foundation and `ZenLib` verification; no vein mining, commands, or preferences exist yet.
- Not yet tested on live Paper, Purpur, or Folia servers.

---

## Contributing

See [CONTRIBUTING.md](CONTRIBUTING.md) for development and pull request guidelines.

---

## License

ZenVeinMine is licensed under the **GNU General Public License v3.0 (GPL-3.0)**. See [LICENSE](LICENSE).
