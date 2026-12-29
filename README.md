# Underground — Minecraft 1.21.1 / NeoForge

A small first playable foundation for a fictional underground-economy mod.

## Build

Requirements: Java 21 and Gradle 8.8+ (the NeoForge ModDevGradle plugin resolves its own Minecraft/NeoForge toolchain).

```bash
gradle build
```

The mod JAR is written to `build/libs/`. Put that JAR into `.minecraft/mods` in a Minecraft 1.21.1 NeoForge installation.

A GitHub Actions workflow is included. Push this project to a GitHub repository and run **Actions → Build Underground mod**; the built JAR is uploaded as the workflow artifact `Underground-1.21.1`.

## Current prototype contents

- Russian item and block names.
- A dedicated creative tab.
- 16 fictionalized substance items with abstract Minecraft status effects.
- Invented crafting components and shapeless crafting recipes. No real-world ingredients, formulas, or production instructions are represented.
- Four simple utility blocks using vanilla textures.

This is an initial prototype, not yet a full simulation: plant growth, interactive laboratory GUIs, economy/NPC trading, addiction/withdrawal progression, overdose events, multiplayer balancing, and dedicated block interactions remain future work. Effects are stylized game effects, not medical descriptions or a simulation of real pharmacology.
