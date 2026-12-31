# CodeAlpha — Java Application using Gradle

A Java application with automated builds, dependency management and tests using Gradle, completed as part of the CodeAlpha DevOps internship. GitHub Actions runs the build on every push, showing a basic CI pipeline.

## Tools used
- Java 17
- Gradle
- JUnit 5
- GitHub Actions (CI)

## Project structure
```text
CodeAlpha_JavaGradle/
├── build.gradle
├── settings.gradle
├── .github/workflows/gradle.yml
└── src/
    ├── main/java/com/bala/App.java
    └── test/java/com/bala/AppTest.java
```

## How to run
Install JDK 17 and Gradle, then:

```bash
gradle build          # compile, test and package
gradle test           # run unit tests only
gradle run --args="Bala"
```

Expected output:
```text
Hello, Bala! Welcome to the CodeAlpha Java Gradle project.
Build automation check: 20 + 22 = 42
```

## CI pipeline
Every push or pull request to `main` triggers GitHub Actions, which:
1. Checks out the code
2. Sets up JDK 17
3. Runs `gradle build` (compile + tests)
4. Runs the application

## What I learned
- Gradle automates compiling, testing and packaging, so builds are repeatable.
- Dependencies are declared in `build.gradle` and downloaded from Maven Central.
- Unit tests catch mistakes automatically before deployment.
- CI runs the same build on a clean machine, so "it works on my laptop" problems surface early.

## Screenshots to add before submission
- [ ] `gradle build` showing BUILD SUCCESSFUL
- [ ] `gradle run` output
- [ ] GitHub Actions workflow run with a green tick
