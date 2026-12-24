# snyk_remediation_test

**Deliberately vulnerable test project. Do not deploy it.**

It exists to exercise the Snyk remediation agent end to end. It contains:

| Kind | Where | Issues |
|---|---|---|
| Dependencies (Snyk Open Source) | `pom.xml` | log4j-core 2.14.1 (Log4Shell), jackson-databind 2.9.8 (set through the `jackson.version` property), commons-collections 3.2.1, snakeyaml 1.26, commons-io 2.6, and httpclient 4.5.2, which pulls in a vulnerable commons-codec |
| Code (Snyk Code) | `src/main/java/...` | SQL injection (`UserServlet`), path traversal (`FileDownloadServlet`), command injection (`PingServlet`), MD5 password hashing (`PasswordHasher`) |
| Container (Snyk Container) | `Dockerfile` | Old base image `eclipse-temurin:17.0.4_8-jre-focal` |

Build with `mvn package` (Java 17).
