# Contributing to ZenVeinMine

Thank you for your interest in contributing to **ZenVeinMine**, part of the **Zen Studios** Minecraft plugin ecosystem.

## Engineering Standards

- **Java & Bytecode:** Write Java 21 code targeting Java 21 bytecode (`--release 21`). Compiler warnings are errors (`-Xlint:all -Werror`).
- **ZenLib First:** Use `ZenLib` for shared infrastructure (scheduling, platform detection, service discovery, and future config/localization/persistence utilities). Never shade `ZenLib` into `ZenVeinMine`.
- **Architecture:** Keep domain logic separate from Paper/Bukkit adapters so business rules remain unit-testable without launching a Minecraft server. Avoid monolithic plugin classes and global mutable state.
- **Folia Safety:** Route entity mutations through entity schedulers, world/block access through region schedulers, and I/O asynchronously. Never block server or region threads.
- **Optional Integrations:** Keep third-party plugin hooks optional and isolated so missing plugins never cause `NoClassDefFoundError`.

## Local Development Commands

Ensure `ZenLib` is checked out as a sibling directory (`../ZenLib`), or pass `-PzenLibDir=/path/to/ZenLib` (or publish `ZenLib` locally with `./gradlew publishToMavenLocal`):

```bash
./gradlew spotlessApply              # Format Java and Gradle Kotlin DSL files
./gradlew spotlessCheck              # Verify formatting without modifying files
./gradlew clean check build          # Compile, check formatting, run tests, and package JAR
./gradlew clean check build -PbuildJava=25
```

## Testing & Verification

- Write meaningful JUnit 5 unit tests for domain logic and edge cases without launching Minecraft.
- Clearly distinguish unit-tested changes from live-server-verified Paper, Purpur, and Folia testing.
- Do not enable `folia-supported: true` in `paper-plugin.yml` until Folia-safe implementation and live Folia server verification are complete.

## Pull Request Checklist

1. Ensure `./gradlew clean check build --no-daemon` passes on JDK 21 (and JDK 25 when available).
2. Update `CHANGELOG.md` under `[Unreleased]`.
3. Update `README.md` if commands, permissions, configuration, or compatibility status change.
4. Keep commits focused, truthful, and descriptive.
