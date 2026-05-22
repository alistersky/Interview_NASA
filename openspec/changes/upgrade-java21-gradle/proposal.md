## Why

Java 11 is no longer receiving public updates, and Java 21 is the current LTS release offering significant improvements in performance, security, and language features (records, pattern matching, virtual threads). Upgrading ensures long-term supportability and access to modern JVM capabilities. Gradle must be updated concurrently to support Java 21's toolchain requirements.

## What Changes

- Upgrade Java source/target compatibility from 11 to 21
- Upgrade Gradle wrapper from 6.8.3 to 8.x (latest stable, compatible with Java 21)
- Upgrade Spring Boot from 2.4.0 to 3.x (required for Java 17+ baseline, fully supports Java 21)
- Update `build.gradle` dependency management plugin and plugin versions to align with Spring Boot 3.x
- Update any deprecated or incompatible API usages uncovered by the upgrade
- Verify all tests pass on the new platform

## Capabilities

### New Capabilities

- `java21-gradle8-platform`: Project runs on Java 21 with Gradle 8, Spring Boot 3.x, and all dependencies updated for compatibility.

### Modified Capabilities

<!-- No existing specs with requirement changes -->

## Impact

- `build.gradle` — Java toolchain, Gradle wrapper version, Spring Boot plugin/BOM version, dependency versions
- `gradle/wrapper/gradle-wrapper.properties` — Gradle distribution URL
- `src/` — Possible code changes if deprecated APIs are used (e.g., `javax.*` → `jakarta.*` for Spring Boot 3.x)
- All existing REST endpoints must continue to function identically
- All existing unit tests must pass
