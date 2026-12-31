
# ECLIPSE
## Technical Foundations

**Document:** 08 - Technical Foundations  
**Version:** 0.1.0  
**Status:** Initial draft  
**Minecraft:** 26.3  
**Mod Loader:** NeoForge 26.3.0.119  
**Java:** 25  
**Mod ID:** `eclipse`

---

## 1. Purpose

This document defines the initial technical foundations of ECLIPSE.

Its purpose is to establish consistent rules for:

- Project structure.
- Registration of items and blocks.
- Resource organization.
- Models and textures.
- Localization.
- Naming conventions.
- Future code organization.

The goal is to keep the project maintainable as its complexity grows.

These rules may evolve when new systems are introduced, but changes should be deliberate and documented.

## 2. Core Principles

ECLIPSE follows these development principles:

1. **Modularity** - each system should have a clearly defined responsibility.
2. **Consistency** - similar elements should follow the same implementation patterns.
3. **Maintainability** - code should remain understandable as the project grows.
4. **Incremental development** - implement and test small pieces before expanding them.
5. **Performance awareness** - avoid unnecessary calculations, excessive ticking and expensive world operations.
6. **Documentation** - important architectural decisions must be recorded.
7. **Version compatibility** - implementation must target the project's actual Minecraft and NeoForge versions.

Avoid introducing abstractions without a concrete reason.

## 3. Project Structure

The initial Java package structure:

```text
pl.kunciak.eclipse
│
├── Eclipse.java
│
└── registry
    ├── ModItems.java
    ├── ModBlocks.java
    └── ModCreativeTabs.java
```

### Responsibilities

**Eclipse.java**

- Main mod entry point.
- Defines the mod ID.
- Connects registration classes to the mod event bus.

**registry/ModItems.java**

- Contains item registrations.
- Should not contain gameplay logic unrelated to registration.

**registry/ModBlocks.java**

- Contains block registrations.
- Future block-specific behavior should be separated when necessary.

**registry/ModCreativeTabs.java**

- Defines creative mode tabs.
- Controls their titles, icons and displayed contents.

### Future packages

As the project expands, additional packages may be introduced:

```text
pl.kunciak.eclipse
│
├── registry
├── item
├── block
├── entity
├── world
├── dimension
├── magic
├── technology
├── research
├── combat
├── progression
├── event
└── client
```

These are planned organizational areas, not currently implemented systems.

A package should be created when it has a real responsibility and enough content to justify separation.

## 4. Registration Rules

### 4.1 Items

All items must be registered through `ModItems`.

Example:

```java
public static final DeferredItem<Item> RESONANT_SHARD =
        ITEMS.registerSimpleItem("resonant_shard");
```

Rules:

- Use `DeferredRegister`.
- Use lowercase `snake_case` identifiers.
- Keep registration names stable.
- Avoid registering the same element in multiple places.
- Prefer explicit registration over unnecessary dynamic systems.

### 4.2 Blocks

All blocks must be registered through `ModBlocks`.

A block may require additional registrations, such as:

- Its block item.
- Block states.
- Models.
- Loot tables.
- Block-specific behavior.

These should be added when needed, rather than creating unnecessary infrastructure in advance.

### 4.3 Creative Tabs

Creative tabs must be registered through `ModCreativeTabs`.

Rules:

- Use translation keys instead of hardcoded display names.
- Use an appropriate registered item as the icon.
- Explicitly control which items appear in each tab.
- Avoid mixing unrelated registration responsibilities.

## 5. Resource Organization

Resources belong under:

```text
src/main/resources/assets/eclipse/
```

Initial structure:

```text
assets/eclipse/
│
├── items/
│   └── resonant_shard.json
│
├── models/
│   └── item/
│       └── resonant_shard.json
│
└── lang/
    ├── en_us.json
    └── pl_pl.json
```

Textures will be stored under:

```text
assets/eclipse/textures/
```

For example:

```text
textures/
├── item/
└── block/
```

Additional resource directories will be introduced when required.

## 6. Item Models

Minecraft 26.3 uses the modern item model definition system.

An item may require two separate JSON files.

### 6.1 Item definition

Location:

```text
assets/eclipse/items/resonant_shard.json
```

Example:

```json
{
  "model": {
    "type": "minecraft:model",
    "model": "eclipse:item/resonant_shard"
  }
}
```

This file connects the registered item to its model.

### 6.2 Item model

Location:

```text
assets/eclipse/models/item/resonant_shard.json
```

Example:

```json
{
  "parent": "minecraft:item/generated",
  "textures": {
    "layer0": "minecraft:item/amethyst_shard"
  }
}
```

This model uses the vanilla amethyst shard texture as a temporary placeholder.

### 6.3 Texture rules

- Custom textures belong to the ECLIPSE resource namespace.
- Vanilla textures may be referenced directly when appropriate.
- Temporary vanilla textures must not be mistaken for final artwork.
- Custom textures should follow a consistent visual style.
- Texture resolution should be selected deliberately.

## 7. Localization

Localization files:

```text
assets/eclipse/lang/
├── en_us.json
└── pl_pl.json
```

Example:

```json
{
  "item.eclipse.resonant_shard": "Resonant Shard",
  "itemGroup.eclipse": "ECLIPSE"
}
```

Polish version:

```json
{
  "item.eclipse.resonant_shard": "Fragment Rezonansowy",
  "itemGroup.eclipse": "ECLIPSE"
}
```

Rules:

- Never hardcode player-facing names in Java.
- Use translation keys.
- Use consistent key naming.
- Keep all supported language files synchronized.
- New content should include translations when introduced.

## 8. Naming Conventions

| Element | Convention | Example |
|---|---|---|
| Java classes | PascalCase | `ModItems` |
| Java methods | camelCase | `registerItems` |
| Java fields | UPPER_SNAKE_CASE | `RESONANT_SHARD` |
| Item IDs | snake_case | `resonant_shard` |
| Block IDs | snake_case | `resonant_ore` |
| Resource files | snake_case | `resonant_shard.json` |
| Translation keys | lowercase dot-separated | `item.eclipse.resonant_shard` |

The mod namespace must remain:

```text
eclipse
```

## 9. Development and Testing Workflow

Every new element should follow a controlled workflow:

1. Define its purpose.
2. Decide which registration system it belongs to.
3. Implement the smallest functional version.
4. Compile the project.
5. Launch Minecraft.
6. Verify registration and behavior.
7. Add models, textures and localization.
8. Test the final result.
9. Commit the changes to Git.

Avoid implementing multiple unrelated systems in one development step.

When an error occurs, isolate its cause before continuing.

## 10. Git and Version Control

Git is the project's source of truth for committed changes.

Rules:

- `master` is the primary branch.
- Commit working, tested changes.
- Use meaningful commit messages.
- Do not commit generated build output.
- Keep experimental changes separate when practical.
- Review changes before committing.

A successful local test does not automatically mean the change exists on GitHub.

## 11. Current Implementation Status

The following functionality has been implemented and tested locally:

| Feature | Status |
|---|---|
| Main mod entry point | Implemented |
| Item registration | Implemented |
| Block registration foundation | Implemented |
| Creative tab registration | Implemented |
| Resonant Shard | Implemented |
| Polish localization | Implemented |
| English localization | Implemented |
| Modern item definition | Implemented |
| Item model | Implemented |
| Vanilla placeholder texture | Implemented |

The Resonant Shard is the first functional content element of ECLIPSE.

Its current texture is temporary.

## 12. Future Considerations

The following systems are not part of the current implementation:

- Custom item behavior.
- Custom blocks and ores.
- Block entities.
- Technology systems.
- Magic systems.
- Research and progression.
- Entities and bosses.
- World generation.
- Dimensions.
- Advanced combat systems.
- Multiplayer-specific synchronization.

They should be designed and introduced independently when the project reaches the appropriate stage.

---

## 13. Architectural Rule

**Do not build infrastructure for hypothetical problems when a simpler solution is sufficient.**

At the same time, do not allow temporary implementations to become permanent architecture without review.

ECLIPSE should grow through deliberate engineering decisions, not accumulated shortcuts.
