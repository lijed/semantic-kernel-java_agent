# AGENTS.md

## Scope
This repository is a minimal Java Semantic Kernel CLI agent.

## Project layout
- `pom.xml`: Maven config, Java version, dependencies, and run plugin setup.
- `src/main/java/com/me/jed/sk/Main.java`: App entrypoint and interactive chat loop.
- `src/main/java/com/me/jed/sk/TimePlugin.java`: Kernel tool function exposed to the model.

## Runtime requirements
- Java: `17` (`<maven.compiler.release>17</maven.compiler.release>` in `pom.xml`).
- Required env var: `OPENAI_API_KEY`.
  - If missing, app prints `Please set the OPENAI_API_KEY environment variable.` and exits.
- Optional env var: `OPENAI_MODEL`.
  - Default: `gpt-4o-mini` (see `Main.java`).

## Build and run
- Build:
  - `mvn clean package`
- Run (configured main class `com.me.jed.sk.Main` via `exec-maven-plugin`):
  - `mvn exec:java`

## Agent behavior in this codebase
- The kernel is created in `Main.java` and registers one plugin:
  - Plugin name: `Time`
  - Source object: `new TimePlugin()`
- Tool calling is enabled with:
  - `ToolCallBehavior.allowAllKernelFunctions(true)`
- The app is an interactive terminal loop:
  - Prompt: `You >`
  - Type `exit` to stop.

## Plugin contract
- `TimePlugin.now(zone)` is annotated as kernel function `now`.
- `zone` is an IANA timezone id (example: `Asia/Shanghai`).
- `zone` default is `Asia/Shanghai`.
- Return value is `LocalDateTime.now(ZoneId.of(zone)).toString()`.

## Dependencies used by app logic
- Semantic Kernel Java:
  - `com.microsoft.semantic-kernel:semantickernel-api:${sk.version}`
  - `com.microsoft.semantic-kernel:semantickernel-aiservices-openai:${sk.version}`
- Logging backend:
  - `org.slf4j:slf4j-simple:2.0.13`

