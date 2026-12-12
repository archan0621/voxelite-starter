# Voxelite Starter

A small, playable Java voxel sandbox for building your own game with Voxelite and Voxelient 0.1.0. Explore procedural terrain, jump across ledges, and build with amber blocks. GitHub's **Use this template** creates a copy you can customize.

## Run

Install **JDK 17 or 21** and use a desktop with OpenGL support. The Gradle Wrapper downloads Gradle and the Maven Central dependencies on the first run.

```bash
git clone https://github.com/archan0621/voxelite-starter.git
cd voxelite-starter
./gradlew :desktop:run
```

On Windows, run `gradlew.bat :desktop:run` in Command Prompt or `.\gradlew.bat :desktop:run` in PowerShell.

| Input | Action |
| --- | --- |
| Mouse and W/A/S/D | Look and move |
| Space | Jump |
| Left click | Break the block under the crosshair |
| Right click | Place an amber block on the selected face |
| Esc | Release the mouse. Left click to capture it again. |

Close the window normally to save chunk edits. The game loads the same `world/` directory on the next run and starts the player at the spawn point. For a fresh world, move that directory before starting. Run one instance per world.

![First-person view of the generated hills and an amber block](docs/desktop.png)

## Run the headless example and tests

```bash
./gradlew build :headless:run
```

The demo creates terrain and places, reads and removes a block. The tests cover terrain across a chunk boundary, block edits, saving and reopening a world, and landing on the generated ground. They run without opening a window.

## Make it your own

- Change [Terrain.java](headless/src/main/java/starter/Terrain.java) to shape the terrain and define block IDs. [StarterWorld.java](headless/src/main/java/starter/StarterWorld.java) sets the seed, spawn, loading radius and save location.
- Add game rules in [StarterGame.java](desktop/src/main/java/starter/desktop/StarterGame.java). It connects the world to Voxelient's first-person controls, rendering and block raycast.
- See [AGENTS.md](AGENTS.md) for extension points and the [official Voxelite documentation](https://archan0621.github.io/voxelite/) for the [0.1.0 API map](https://archan0621.github.io/voxelite/api/).

CI builds and runs the headless tests on Linux, macOS and Windows. OpenGL rendering and gameplay responses to test input were verified on macOS with Apple Silicon. Linux and Windows desktop rendering and controls await a graphical test. The sample is single-player.

This is an independent voxel game template. It has no Mojang or Microsoft affiliation and targets its own world format and rules.

## License

[Apache-2.0](LICENSE). See [third-party notices](THIRD_PARTY_NOTICES.md) for dependency terms and texture provenance.
