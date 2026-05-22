## 1. Gradle Wrapper Upgrade

- [x] 1.1 Update `gradle/wrapper/gradle-wrapper.properties` distributionUrl to Gradle 8.8 (or latest stable 8.x)
- [x] 1.2 Run `./gradlew --version` and confirm Gradle 8.x is reported with no fatal errors

## 2. Build Script Updates

- [x] 2.1 Update `org.springframework.boot` plugin version to 3.3.x (latest stable) in `build.gradle`
- [x] 2.2 Update `io.spring.dependency-management` plugin version to 1.1.x in `build.gradle`
- [x] 2.3 Replace `sourceCompatibility = '11'` with a Java toolchain block targeting Java 21

## 3. Dependency Compatibility Check

- [x] 3.1 Verify Retrofit2 2.9.0 resolves without conflicts under Spring Boot 3.x BOM; upgrade to latest 2.x if needed
- [x] 3.2 Run `./gradlew dependencies` and confirm no unresolved or conflicting dependencies

## 4. Build and Test Verification

- [x] 4.1 Run `./gradlew clean build` and confirm compilation succeeds with zero errors
- [x] 4.2 Run `./gradlew test` and confirm all existing tests pass
- [x] 4.3 Start the application and confirm the Spring Boot context loads without errors
