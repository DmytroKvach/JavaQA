JavaQA

Java practice and learning projects.

Technologies

- Java 25
- IntelliJ IDEA
- Git
- GitHub

Project structure

- src/main/java — source code
- src/test/java — test code

Description

This repository contains Java exercises and practical tasks completed during my Java learning journey.

## LPR unit testing exercise

`src/main/java/lpr/LprTasks.java` validates registration usernames. A username must
start with an ASCII letter and contain 3 to 20 characters. The remaining characters
may be ASCII letters, digits or underscores. Null, empty and whitespace-containing
inputs return `false`.

Install JDK 25 and Maven 3.9. Run `mvn -version` to check that Maven uses JDK 25.
From the directory containing `pom.xml`, run:

```sh
mvn test
```

Maven compiles the source and runs the JUnit 5 tests in
`src/test/java/lpr/LprTasksTest.java`. The suite checks valid formats, invalid
inputs and both ends of the length range. Each parameterized input counts as a
separate test in Maven's summary. Look for zero failures and errors and
`BUILD SUCCESS`. Per-class results are in `target/surefire-reports/`.
