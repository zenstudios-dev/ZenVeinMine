# Changelog

All notable changes to **ZenVeinMine** will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/), and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

### Added

- Initial Gradle 9.9.4 Kotlin DSL project structure targeting Java 21 bytecode and Paper 1.21 API (`paper-plugin.yml`).
- Required runtime dependency declaration on `ZenLib` (`join-classpath: true`) with local composite-build integration (`includeBuild("../ZenLib")`).
- Minimal `ZenVeinMinePlugin` lifecycle foundation and JUnit 5 compatibility tests.
- Spotless formatting (Google Java Format and ktfmt), `-Xlint:all -Werror`, and GitHub Actions CI workflow.
- Comprehensive `README.md`, `CONTRIBUTING.md`, prioritized roadmap, and GNU GPL-3.0 `LICENSE`.
