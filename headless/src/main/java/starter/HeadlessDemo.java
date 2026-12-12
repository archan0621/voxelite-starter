package starter;

import java.io.IOException;
import java.nio.file.Path;

import com.badlogic.gdx.math.Vector3;
import kr.co.voxelite.engine.VoxeliteEngine;

public final class HeadlessDemo {
    private HeadlessDemo() {
    }

    public static void main(String[] args) throws IOException {
        VoxeliteEngine engine = StarterWorld.open(Path.of("build", "demo-world"));
        try {
            var world = engine.getWorld();
            var position = new Vector3(StarterWorld.SPAWN_X, 30, StarterWorld.SPAWN_Z);
            engine.addBlock(position, Terrain.AMBER);
            if (world.getBlockType(position) != Terrain.AMBER) {
                throw new IllegalStateException("Placed block was not found");
            }
            if (!engine.removeBlock(position) || world.hasBlock(position)) {
                throw new IllegalStateException("Block removal did not update the world");
            }
            System.out.println("Generated terrain; placed, read and removed an amber block.");
        } finally {
            engine.dispose();
        }
    }
}
