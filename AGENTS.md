# Voxelite Starter development

Use JDK 17 or 21 and the checked-in Gradle Wrapper. The build resolves dependencies from Maven Central. Keep it runnable from a clone without adjacent engine checkouts.

## Build and verify

- Run `./gradlew build :headless:run` to compile both modules, run tests and exercise the console demo. Use `.\gradlew.bat` on Windows PowerShell.
- Run `./gradlew :desktop:run` from the checkout in a graphical session. Check WASD, mouse look, collision, jumping and both block-edit controls.
- Use temporary save directories for tests. The desktop game uses `world/`; the headless demo uses its build directory.

## Source map

- `headless` uses Voxelite 0.1.0. `StarterWorld.open(Path)` configures and initializes a `VoxeliteEngine`. `Terrain` implements `IChunkGenerator` using chunk-local coordinates for writes and world coordinates for height sampling.
- `desktop` uses Voxelient 0.1.0 and LibGDX's LWJGL3 backend. `DesktopLauncher` opens the window. `StarterGame` initializes the client on the render thread, calls `VoxelientEngine.update(float)` before `render()`, forwards resize and disposes the client before disposing the world.
- `VoxelientEngine.getRaycastHit()` supplies the selected block and the adjacent placement position. Use `addBlock` and `removeBlock` on the engine so edits reach meshing and physics. Check occupied cells and player collision before placing a block.
- The block atlas in `desktop/src/main/resources/starter/blocks.png` uses a 16 × 16 tile grid. Block IDs select consecutive tiles in the first row. Give new block types matching tile IDs or supply a `textureProvider` through the client builder.

## Extend the game

Start with the smallest game rule you can exercise in a generated world. Put terrain, block rules and state that need no graphics in `headless`. Keep input and presentation in `desktop`. Add a headless regression test for rule changes and run the desktop game when a change affects rendering or input.

Use the [0.1.0 API map](https://archan0621.github.io/voxelite/api/) and the tagged [Voxelite](https://github.com/archan0621/voxelite/tree/v0.1.0) and [Voxelient](https://github.com/archan0621/voxelient/tree/v0.1.0) source for available APIs.
