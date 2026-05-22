## Context

The project is a Spring Boot 2.4.0 REST API built on Java 11 and Gradle 6.8.3. The upgrade path involves three interdependent version bumps:

- **Java 11 → 21**: The latest LTS with virtual threads, records, pattern matching, and sealed classes.
- **Gradle 6.8.3 → 8.x**: Gradle 8 is required to support Java 21 toolchains; Gradle 7.x has partial support but 8.x is the stable choice.
- **Spring Boot 2.4.0 → 3.x**: Spring Boot 3.x requires Java 17 as a minimum and is the only Spring Boot line actively maintained with Java 21 support. It also migrates from `javax.*` to `jakarta.*` namespaces.

No `javax.*` imports exist in the current codebase, which eliminates the most common Spring Boot 3 migration pain point.

## Goals / Non-Goals

**Goals:**
- Run the project on Java 21 JVM and language level
- Use Gradle 8.x (latest stable) via the Gradle Wrapper
- Upgrade Spring Boot to 3.x with all compatible dependency versions
- Retain all existing REST API behavior and test coverage
- Keep Retrofit2 and Jackson dependencies at compatible versions

**Non-Goals:**
- Adopting new Java 21 language features (records, virtual threads) — this is a platform upgrade only
- Refactoring application logic or adding new features
- Changing the build system (Gradle stays, no Maven migration)

## Decisions

### Decision 1: Gradle 8.x (not 7.x)

**Chosen:** Gradle 8.x (latest stable, e.g., 8.7 or 8.8)

**Rationale:** Gradle 7.x can run on Java 21 but emits deprecation warnings for APIs removed in Gradle 8. Since we are upgrading anyway, moving directly to 8.x avoids a two-step migration and aligns with the current Gradle release line.

**Alternative considered:** Gradle 7.6 — compatible with Java 21 but requires another upgrade soon.

### Decision 2: Spring Boot 3.x (not 2.7.x)

**Chosen:** Spring Boot 3.x (e.g., 3.3.x latest stable)

**Rationale:** Spring Boot 2.x reached end-of-life in November 2023. Java 21 is officially supported only in Spring Boot 3.2+. Staying on 2.x would require a subsequent upgrade and leaves the project on an unsupported baseline.

**Alternative considered:** Spring Boot 2.7.x with Java 21 — technically runs but is unsupported and will not receive security patches.

### Decision 3: Java Toolchain declaration

**Chosen:** Use Gradle Java toolchain (`java { toolchain { languageVersion = JavaLanguageVersion.of(21) } }`) rather than `sourceCompatibility`/`targetCompatibility`.

**Rationale:** Gradle toolchains auto-provision the correct JDK, making CI and developer environments more reproducible. `sourceCompatibility` alone doesn't guarantee the build JVM version.

### Decision 4: Retain Retrofit2 2.9.0

**Chosen:** Keep Retrofit2 at 2.9.0 (or upgrade to latest 2.x).

**Rationale:** Retrofit2 2.9.0 is compatible with Java 21 and Spring Boot 3.x. No breaking changes affect this project's usage. A version bump to the latest 2.x is optional but low-risk.

## Risks / Trade-offs

- **Spring Boot 3 `javax` → `jakarta` namespace change** → Mitigation: Verified no `javax.*` imports exist in source; risk is already eliminated.
- **Gradle 8 removes deprecated APIs used in plugins** → Mitigation: The only plugins used (`org.springframework.boot`, `io.spring.dependency-management`, `java`) all have Gradle 8-compatible versions available via Spring Boot 3.x plugin releases.
- **`io.spring.dependency-management` version must align with Spring Boot 3.x** → Mitigation: Use version `1.1.x` which is the Spring Boot 3-compatible release of the plugin.
- **Build environment may not have Java 21 installed** → Mitigation: Gradle toolchain support can auto-download; document JDK 21 requirement clearly.

## Migration Plan

1. Update `gradle/wrapper/gradle-wrapper.properties` to Gradle 8.x distribution URL.
2. Update `build.gradle`: Spring Boot plugin to 3.3.x, dependency-management plugin to 1.1.x, replace `sourceCompatibility` with Java toolchain targeting Java 21.
3. Run `./gradlew clean build` and resolve any compilation or test failures.
4. Verify all REST endpoints behave correctly.

**Rollback:** Revert `gradle-wrapper.properties` and `build.gradle` to original values — no database or infrastructure changes to undo.
