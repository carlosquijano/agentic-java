# SPEC-M1.md — agentic-java
## Milestone 1 — Foundation
> Repo: https://github.com/cq8080/agentic-java
> Stack: Java 21 · Spring Boot 4.0.3 · WebFlux · Gradle multi-module
> Package: io.github.cq8080.agentic
> License: Apache 2.0
> Methodology: Spec Driven Development — no code without an approved spec

---

## 1. Scope

Establish the correct foundation for `agentic-java` as an independent
open-source project. Clears all technical debt inherited from
`minimal-java-agent` and sets the structural baseline for M2–M7.

No new features. No new endpoints. Foundation only.

---

## 2. Changes

### 2.1 Rename root project

`settings.gradle`:

```groovy
rootProject.name = 'agentic-java'
```

---

### 2.2 Gradle multi-module structure

Convert to multi-module build. `agent-core` is the first subproject.

**Target structure:**

```
agentic-java/
├── agent-core/
│   ├── src/
│   │   ├── main/java/io/github/cq8080/agentic/core/
│   │   │   ├── AgentApplication.java
│   │   │   ├── controller/
│   │   │   │   └── AgentController.java
│   │   │   ├── component/
│   │   │   │   └── AgentInfoProvider.java
│   │   │   └── model/
│   │   │       └── ChatResponse.java
│   │   └── resources/
│   │       └── prompts/
│   │           └── system.st
│   └── test/java/io/github/cq8080/agentic/core/
├── build.gradle
└── settings.gradle
```

**Root `build.gradle`:**

```groovy
plugins {
    id 'java'
    id 'org.springframework.boot' version '4.0.3' apply false
    id 'io.spring.dependency-management' version '1.1.7' apply false
}

allprojects {
    group = 'io.github.cq8080'
    version = '0.1.0-SNAPSHOT'
}

subprojects {
    apply plugin: 'java'
    apply plugin: 'io.spring.dependency-management'

    java {
        sourceCompatibility = JavaVersion.VERSION_21
    }

    repositories {
        mavenCentral()
    }
}
```

**`agent-core/build.gradle`:**

```groovy
apply plugin: 'org.springframework.boot'

dependencies {
    implementation 'org.springframework.boot:spring-boot-starter-webflux'
    implementation 'org.springframework.ai:spring-ai-ollama-spring-boot-starter'
    implementation 'org.springdoc:springdoc-openapi-starter-webflux-ui:2.8.6'
    testImplementation 'org.springframework.boot:spring-boot-starter-test'
}
```

---

### 2.3 Package rename

Rename all packages: `com.example.agent` → `io.github.cq8080.agentic.core`

| Before | After |
|---|---|
| `com.example.agent` | `io.github.cq8080.agentic.core` |
| `com.example.agent.controller` | `io.github.cq8080.agentic.core.controller` |
| `com.example.agent.component` | `io.github.cq8080.agentic.core.component` |
| `com.example.agent.model` | `io.github.cq8080.agentic.core.model` |

Files to update: all `.java` under `src/main/` and `src/test/`.

---

### 2.4 Springdoc OpenAPI

Swagger UI at `/swagger-ui.html` in dev.

**`agent-core/src/main/resources/application.yml`:**

```yaml
springdoc:
  api-docs:
    path: /api-docs
  swagger-ui:
    path: /swagger-ui.html
    enabled: true
```

---

### 2.5 docs/ structure

```
docs/
├── specs/
│   ├── SPEC-TEMPLATE.md
│   └── SPEC-M1.md
└── api/
    └── .gitkeep
```

---

### 2.6 CONTRIBUTING.md

Spec-driven development flow + commit convention + branch naming.

---

### 2.7 CODE_OF_CONDUCT.md

Contributor Covenant v2.1.

---

### 2.8 README rewrite

Replace minimal-java-agent content with agentic-java.

Required sections: description · badges · module overview · quick start ·
API endpoints · ROADMAP reference · contributing reference · license.

---

## 3. Execution Order

| # | Change | Commit |
|---|---|---|
| 1 | Rename root project | `chore(m1): rename root project to agentic-java` |
| 2 | Gradle multi-module + agent-core | `chore(m1): convert to gradle multi-module` |
| 3 | Package rename | `chore(m1): rename packages to io.github.cq8080` |
| 4 | Springdoc OpenAPI | `feat(agent-core): add springdoc openapi` |
| 5 | docs/ structure + SPEC-TEMPLATE | `docs(m1): add docs structure and spec template` |
| 6 | CONTRIBUTING.md | `docs(m1): add contributing guide` |
| 7 | CODE_OF_CONDUCT.md | `docs(m1): add code of conduct` |
| 8 | README rewrite | `docs(m1): rewrite readme for agentic-java` |

One commit per change. Final PR → squash merge → main.

---

## 4. Definition of Done

- [ ] `./gradlew :agent-core:build` passes
- [ ] `./gradlew :agent-core:test` passes — 100% coverage maintained
- [ ] No references to `minimal-java-agent` or `com.example.agent`
- [ ] Swagger UI loads at `http://localhost:8080/swagger-ui.html`
- [ ] `docs/specs/SPEC-M1.md` present in repo
- [ ] `CONTRIBUTING.md` and `CODE_OF_CONDUCT.md` present
- [ ] README renders correctly on GitHub
- [ ] Zero compiler warnings

---

## 5. Out of Scope — M1

- ❌ Conversation memory (M2)
- ❌ Streaming (M3)
- ❌ Docker compose files (M3)
- ❌ Redis / MySQL (M4+)
- ❌ Tool calling (M5)
- ❌ Security / API Key (M7)
- ❌ Any new endpoints

---

*SPEC-M1 · agentic-java · approved*
