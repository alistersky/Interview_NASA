## ADDED Requirements

### Requirement: Project builds on Java 21
The project SHALL compile and pass all tests using Java 21 as the language level and JVM target, configured via Gradle Java toolchain.

#### Scenario: Clean build succeeds on Java 21
- **WHEN** `./gradlew clean build` is executed with a Java 21 JDK available
- **THEN** compilation succeeds with zero errors and all tests pass

#### Scenario: Toolchain targets Java 21
- **WHEN** the Gradle build configuration is inspected
- **THEN** the Java toolchain language version SHALL be set to 21 (not `sourceCompatibility`)

### Requirement: Gradle Wrapper uses Gradle 8.x
The project SHALL use Gradle 8.x (latest stable) via the Gradle Wrapper to ensure full Java 21 toolchain support.

#### Scenario: Wrapper distribution is Gradle 8.x
- **WHEN** `gradle/wrapper/gradle-wrapper.properties` is read
- **THEN** the `distributionUrl` SHALL reference a Gradle 8.x distribution (e.g., 8.7 or later)

#### Scenario: Gradle wrapper executes without deprecation errors
- **WHEN** `./gradlew --version` is run
- **THEN** no build failures or fatal deprecation errors are reported

### Requirement: Spring Boot upgraded to 3.x
The project SHALL use Spring Boot 3.x (minimum 3.2.0) and the compatible `io.spring.dependency-management` plugin 1.1.x.

#### Scenario: Spring Boot 3.x plugin declared
- **WHEN** `build.gradle` is inspected
- **THEN** the `org.springframework.boot` plugin version SHALL be 3.x and `io.spring.dependency-management` SHALL be 1.1.x or higher

#### Scenario: Application starts successfully
- **WHEN** the Spring Boot application is started
- **THEN** the application context loads without errors and the REST API is reachable

### Requirement: All existing REST endpoints remain functional
All existing REST endpoints SHALL continue to respond correctly after the upgrade, with no change to request/response contracts.

#### Scenario: Endpoints respond after upgrade
- **WHEN** the upgraded application is running and existing endpoints are called
- **THEN** they SHALL return the same HTTP status codes and response structure as before the upgrade

### Requirement: All existing tests pass
All existing unit tests SHALL pass without modification after the upgrade.

#### Scenario: Test suite green after upgrade
- **WHEN** `./gradlew test` is executed on the upgraded project
- **THEN** all tests SHALL pass with no failures or errors
