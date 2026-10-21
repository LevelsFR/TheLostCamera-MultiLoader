# The Lost Camera

The Lost Camera is an exploration and photography mod for Minecraft 26.1.2, 26.2 and 26.3, available on Fabric and NeoForge.

Discover forgotten ruins, photograph their remains, watch the past rebuild itself, and keep the memories in a personal Field Album.

## v1.0.0

This is the complete v1.0.0 multiloader project. Every supported target uses the common gameplay and resource layer with a small Fabric or NeoForge adapter.

Supported targets:

- Fabric 26.1.2, 26.2 and 26.3
- NeoForge 26.1.2, 26.2 and 26.3

Java 25 is required. Fabric installations also require Fabric API. The NeoForge 26.3 build currently targets NeoForge `26.3.0.1-beta`.

## Project layout

- `common/`: gameplay, data, resources and loader-neutral client code
- `fabric/` and `neoforge/`: loader integrations for 26.1.2
- `versions/26.2/` and `versions/26.3/`: version-specific build projects and metadata
- `.run/`: shareable IntelliJ Gradle run configurations for every client/server target and aggregate build

## Build

Use the Gradle wrapper with Java 25:

```text
gradlew assembleAllVersions
```

The combined installable jars are written to `build/all-versions/<minecraft>/<loader>/`. `assembleAll` is an alias for the same aggregate build.

## Project guide and verified downloads

[Complete project guide](docs/PROJECT_GUIDE.md) — features, dependency metadata, commands, configuration, source map and build instructions.

- [Source repository](https://github.com/LevelsFR/TheLostCamera-MultiLoader/tree/master) (public).
- [CurseForge](https://www.curseforge.com/minecraft/mc-mods/the-lost-camera) — published project verified under LevelsFR.
- Modrinth: no matching project found in the public LevelsFR project list checked on 2026-10-21.
