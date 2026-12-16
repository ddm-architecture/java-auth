# DDM — Auth

Authentication module for the Distributed Development Monolith (DDM) architecture.

This module is responsible for user authentication and the associated user data. It can be developed, tested, and versioned independently while being integrated into the main application.

## Features

- User authentication (sign in).
- Demonstration token generation.
- Independent module development and testing.
- Integration with shared infrastructure and utilities.
- Explicit module configuration using Spring.

## Installation

This module is available on Maven Central.

Add the following dependency to your `pom.xml`:

```xml
<dependency>
    <groupId>io.github.ddm-architecture</groupId>
    <artifactId>java-auth</artifactId>
    <version>0.1.0</version>
</dependency>
```

To install the module locally:

```bash
mvn clean install
```

## Standalone Execution

The module provides a standalone application for independent development and testing.

```bash
mvn clean spring-boot:test-run
```

Authenticate an existing user:

```bash
curl -X POST http://localhost:8080/api/auth/sign-in \
  -H "Content-Type: application/json" \
  -d '{"email":"john@example.com"}'
```

The standalone application includes its own database configuration, schema, and seed data.

These components are located under `src/test` and are not included in the published module artifact.

The authentication mechanism is intentionally simplified and is intended exclusively for demonstration and testing purposes.

## Versioning

This module follows [Semantic Versioning](https://semver.org/).

To update the module version:

```bash
mvn versions:set -DnewVersion=0.2.0 -DgenerateBackupPoms=false
```

To publish a new version to Maven Central:

```bash
mvn clean deploy -Prelease
```

## Module Integration

The module exposes an explicit Spring configuration class that defines its components and dependencies.

To integrate the module into the main application, import `AuthConfiguration`:

```java
import org.ddm.auth.config.AuthConfiguration;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

@Configuration(proxyBeanMethods = false)
@Import(AuthConfiguration.class)
public class ModulesConfiguration {
}
```

The main application is responsible for providing the required infrastructure and managing database initialization.

## Architecture

This repository is part of the Distributed Development Monolith (DDM) architecture.

Auth encapsulates authentication-related business logic and data access within an independent module, using shared infrastructure provided by the `java-shared` package.

The module does not depend on other business modules. Its components and dependencies are explicitly defined through Spring configuration.

Although developed and versioned independently, this module is integrated into the main application and executed as part of a single deployable monolith.

## Related Repositories

- [DDM — Java Shared](https://github.com/ddm-architecture/java-shared)
- [DDM — Java Organizations](https://github.com/ddm-architecture/java-organizations)
- [DDM — Java Backend](https://github.com/ddm-architecture/java-backend)

## License

This project is licensed under the MIT License. See the [LICENSE](LICENSE) file for details.