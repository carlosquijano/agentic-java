# SPEC-M2.md — Conversation Memory & Refactor
## Milestone 2 — Persistence Layer & Identity
> Repo: https://github.com/cq8080/agentic-java
> Stack: Java 21 · Spring Boot 4.0.3 · JPA · H2
> Package: io.github.cq8080.agentic
> Methodology: Spec Driven Development

---

## 1. Scope
This milestone has a dual purpose:
1. **Final Identity:** Eliminate all traces of `com.example` and `minimal-java-agent`, consolidating `io.github.cq8080.agentic` as the root package.
2. **Persistent Memory:** Implement conversation message storage via JPA + H2 to provide historical context between application restarts.

---

## 2. Changes

### 2.1 Refactor: Package Identity
Global migration to reflect **M.O.B.I.™** identity:
- Rename `com.example.agent` → `io.github.cq8080.agentic`.
- Update `package` declarations in all `.java` files.
- Update `import` statements in tests.
- Update `group` ID in `build.gradle`.

### 2.2 Persistence (M2 Roadmap)
Implementation based on `ROADMAP.md`:
- **Dependencies:** Add `spring-boot-starter-data-jpa` and `com.h2database:h2`.
- **Entities:** - `ConversationMessage`: JPA mapping for chat messages.
    - `ConversationRepository`: Spring Data repository interface.
- **Optional ID:** The `conversationId` in requests becomes optional. If omitted, the chat remains stateless.

### 2.3 Documentation Update
Final polish of `README.md`:
- Fix clone URLs and badges currently pointing to `minimal-java-agent`.
- Reflect the new package structure.
- Add "Memory Management" section explaining `conversationId` usage.

---

## 3. Execution Order

| # | Change                | Commit                                                      |
|---|-----------------------|-------------------------------------------------------------|
| 1 | Global Package Rename | `chore(m2): rename com.example to io.github.cq8080.agentic` |
| 2 | Add JPA Dependencies  | `chore(m2): add spring-data-jpa and h2`                     |
| 3 | Memory Implementation | `feat(m2): implement persistent conversation memory`        |
| 4 | README Final Polish   | `docs(m2): update readme identity and memory docs`          |

---

## 4. Definition of Done
- [ ] `./gradlew build` passes (no compilation errors from package renaming).
- [ ] No directories or references to `com.example` remain.
- [ ] `README.md` shows correct updated commands.
- [ ] Messages persist in H2 and are retrievable via `conversationId`.
- [ ] `docs/specs/SPEC-M2.md` approved and merged to main.

---
*SPEC-M2 · agentic-java · approved*