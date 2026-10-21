# The Lost Camera — project guide

Exploration photography that restores forgotten ruins and records discoveries in a Field Album.

Source and publication snapshot: **2026-10-21**. This guide describes the checked-out source; a download page can contain an earlier release.

## Status and official links

- [Source repository](https://github.com/LevelsFR/TheLostCamera-MultiLoader/tree/master) (public).
- [CurseForge](https://www.curseforge.com/minecraft/mc-mods/the-lost-camera) — published project verified under LevelsFR.
- Modrinth: no matching project found in the public LevelsFR project list checked on 2026-10-21.

## Features in the current source

- Photograph ruins and trigger reconstruction of their former appearance.
- Field Album and client photo capture, zoom and photo interface systems.
- Shared gameplay and resource layers with Fabric and NeoForge adapters.
- Configured 26.1.2, 26.2 and 26.3 targets requiring Java 25.

## Compatibility and dependencies

| Component | Value |
| --- | --- |
| Source version | `1.0.0` |
| Minecraft baseline | `26.1.2` |
| JDK | `25` |
| Active branch | `master` |

| Loader | Dependency | Declared constraint | Requirement |
| --- | --- | --- | --- |
| Fabric | `fabricloader` | `>=0.19.3` | required |
| Fabric | `minecraft` | `=26.1.2` | required |
| Fabric | `java` | `>=25` | required |
| Fabric | `fabric-api` | `*` | required |
| NeoForge | `neoforge` | `[26.1.2,)` | required; BOTH |
| NeoForge | `minecraft` | `[26.1.2]` | required; BOTH |

The table reflects loader metadata. Build-time version pins are in [gradle.properties](../gradle.properties). A dependency used only for compilation or optional integration is not automatically required for every installation.

### Additional configured source targets

| Source directory | Minecraft | JDK | Version properties |
| --- | --- | --- | --- |
| `26.2` | `26.2` | `25` | [versions/26.2/gradle.properties](../versions/26.2/gradle.properties) |
| `26.3` | `26.3` | `25` | [versions/26.3/gradle.properties](../versions/26.3/gradle.properties) |

A configured source target is not a statement that a matching public release or runtime qualification exists.

## Installation and first use

1. Choose a released JAR matching both the Minecraft version and loader, when this project has a release page.
2. Install the required dependencies declared for that loader. A source-only development version may require locally built dependencies.
3. Use a separate development instance for unreleased builds. Keep client-side integrations on the correct side and follow the main README for server installation.
4. Start the game/server once to create configuration, then use the project settings or documented commands.

## Command implementation reference

These are literal builder nodes found in each source file, not independent full command syntaxes. Read the builder tree for nesting, arguments and permissions.

| Source | Declared command nodes |
| --- | --- |
| [common/src/main/java/com/levelscraft7/thelostcamera/ruin/RuinDebugCommands.java](../common/src/main/java/com/levelscraft7/thelostcamera/ruin/RuinDebugCommands.java) | `thelostcamera`, `scan_ruin`, `restore_nearest`, `validate_ruins`, `album`, `clear` |

## Configuration and saved data

Configuration and persistence entry points are listed in the source map below and in the existing project documentation.

Keep world data and player data with the matching world backup. Use the mod-specific reload/configuration route documented in the main README; changing an arbitrary file does not imply live reloading. Do not copy development-world data into the source repository.

## Source map

| Directory | Responsibility |
| --- | --- |
| [common](../common) | Shared behavior and resources; loader-independent contracts where the architecture provides them. |
| [fabric](../fabric) | Fabric entrypoints, metadata and platform integration. |
| [neoforge](../neoforge) | NeoForge entrypoints, metadata and platform integration. |
| [src](../src) | Root source sets and resources for this project architecture. |
| [versions](../versions) | Additional version-specific source/build targets. |
| [gradle](../gradle) | Committed wrapper and build configuration. |

Metadata: [fabric/src/main/resources/fabric.mod.json](../fabric/src/main/resources/fabric.mod.json), [neoforge/src/main/resources/META-INF/neoforge.mods.toml](../neoforge/src/main/resources/META-INF/neoforge.mods.toml).

| Package | Entry points to inspect |
| --- | --- |
| `com/levelscraft7/thelostcamera/client/network` | [common/src/main/java/com/levelscraft7/thelostcamera/client/network/ClientPayloadHandlers.java](../common/src/main/java/com/levelscraft7/thelostcamera/client/network/ClientPayloadHandlers.java) |
| `com/levelscraft7/thelostcamera/config` | [common/src/main/java/com/levelscraft7/thelostcamera/config/ModConfig.java](../common/src/main/java/com/levelscraft7/thelostcamera/config/ModConfig.java) |
| `com/levelscraft7/thelostcamera/network` | [common/src/main/java/com/levelscraft7/thelostcamera/network/ClientPayloadBridge.java](../common/src/main/java/com/levelscraft7/thelostcamera/network/ClientPayloadBridge.java), [common/src/main/java/com/levelscraft7/thelostcamera/network/ClientUiBridge.java](../common/src/main/java/com/levelscraft7/thelostcamera/network/ClientUiBridge.java), [common/src/main/java/com/levelscraft7/thelostcamera/network/ServerPayloadHandlers.java](../common/src/main/java/com/levelscraft7/thelostcamera/network/ServerPayloadHandlers.java), [fabric/src/main/java/com/levelscraft7/thelostcamera/network/FabricNetworking.java](../fabric/src/main/java/com/levelscraft7/thelostcamera/network/FabricNetworking.java) (additional classes in the same package) |
| `com/levelscraft7/thelostcamera/network/payload` | [common/src/main/java/com/levelscraft7/thelostcamera/network/payload/AlbumSnapshotPayload.java](../common/src/main/java/com/levelscraft7/thelostcamera/network/payload/AlbumSnapshotPayload.java), [common/src/main/java/com/levelscraft7/thelostcamera/network/payload/ArchivePhotoPayload.java](../common/src/main/java/com/levelscraft7/thelostcamera/network/payload/ArchivePhotoPayload.java), [common/src/main/java/com/levelscraft7/thelostcamera/network/payload/CameraFocalPayload.java](../common/src/main/java/com/levelscraft7/thelostcamera/network/payload/CameraFocalPayload.java), [common/src/main/java/com/levelscraft7/thelostcamera/network/payload/CaptureReadyPayload.java](../common/src/main/java/com/levelscraft7/thelostcamera/network/payload/CaptureReadyPayload.java) (additional classes in the same package) |

## Build from source

Run commands from the repository root using a matching JDK and the committed Gradle wrapper.

```powershell
.\gradlew.bat assembleAllVersions
```

Loader JARs are normally written under the corresponding `build/libs` directory. Aggregate projects document their collected artifact layout in the main README or build helper.

## Documentation index

- [CHANGELOG.md](../CHANGELOG.md)
- [README.md](../README.md)
- [docs/INTELLIJ_RUNS.md](../docs/INTELLIJ_RUNS.md)

## Validation and reporting a problem

A source audit, successful compilation, automated checks and in-game validation are different forms of evidence. This documentation update alone does not establish runtime compatibility. Preserve the project-specific remaining release gates.

When reporting a problem, include:

- Exact mod version, Minecraft version, loader and dependency versions.
- Client, integrated server or dedicated-server context.
- Minimal reproduction steps and the relevant log/stack trace.
- Configuration or datapack excerpts required to reproduce it, with credentials and personal data removed.

Before a release, compile every affected loader and configured version, inspect packaged metadata/resources, and perform the relevant client and dedicated-server checks. Rendering, interactions, networking and persistence need real runtime validation.

## License and attribution

See [LICENSE](../LICENSE). Retain upstream notices and third-party asset attribution.
