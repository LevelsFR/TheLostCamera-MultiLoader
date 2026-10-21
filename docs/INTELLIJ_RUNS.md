# IntelliJ runs

Import the root `settings.gradle` as the main IntelliJ project. This is the v1.0.0 multiloader project, not a NeoForge-only 26.2 project. The root project contains the 26.1.2 Fabric and NeoForge modules. The `versions/26.2` and `versions/26.3` folders are independent Gradle builds that reuse `common/` and the loader adapter sources.

In the current IntelliJ workspace, the Gradle view is configured with three linked builds: `thelostcamera` (26.1.2), `thelostcamera-26.2` and `thelostcamera-26.3`. Each build exposes its own `fabric` and `neoforge` modules.

The Gradle JVM for all three linked builds is **Java 25**, matching each version's `gradle.properties`.

The shareable configurations in `.run/` contain the complete matrix. The names use the format `The Lost Camera - <Minecraft> - <Loader> - <Side>` so the target is explicit at a glance:

- six client runs: Fabric and NeoForge for 26.1.2, 26.2 and 26.3;
- six server runs: Fabric and NeoForge for 26.1.2, 26.2 and 26.3;
- `The Lost Camera - Assemble All Versions`;
- `The Lost Camera - Assemble All`.

Run matrix:

| Minecraft | Fabric project task | NeoForge project task |
|---|---|---|
| 26.1.2 | `:fabric:runClient` / `:fabric:runServer` | `:neoforge:runClient` / `:neoforge:runServer` |
| 26.2 | `versions/26.2`, `:fabric:runClient` / `:fabric:runServer` | `versions/26.2`, `:neoforge:runClient` / `:neoforge:runServer` |
| 26.3 | `versions/26.3`, `:fabric:runClient` / `:fabric:runServer` | `versions/26.3`, `:neoforge:runClient` / `:neoforge:runServer` |

The aggregate configurations launch the root `assembleAllVersions` or `assembleAll` task. The final jars are copied to `build/all-versions/` by version and loader. Server configurations use the loader's configured server arguments; they do not alter the packaged mod.

Fabric 26.3 uses the default LWJGL allocator in its development run. A prior `-Dorg.lwjgl.system.allocator=system` override did not prevent native exits in `jvm.dll` (`0xC0000005` / `0xC0000409`) and has been removed. During the v1.0.0 release check, one client launch exited with `0xC0000409` after mod initialization; two subsequent launches completed resource loading and remained active until stopped. The cause of the native exit is unresolved, and an in-world session is still required before marking this target fully validated.
