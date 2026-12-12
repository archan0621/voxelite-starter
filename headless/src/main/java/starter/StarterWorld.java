package starter;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import kr.co.voxelite.engine.VoxeliteEngine;
import kr.co.voxelite.world.IChunkLoadPolicy;

/** Configures the same world for headless checks and for the game. */
public final class StarterWorld {
    public static final long SEED = 397L;
    static final float SPAWN_X = 8f;
    static final float SPAWN_Z = 8f;
    private static final int VIEW_RADIUS = 3;
    private static final int KEEP_RADIUS = VIEW_RADIUS + 1;

    private StarterWorld() {
    }

    public static VoxeliteEngine open(Path saveDirectory) throws IOException {
        Files.createDirectories(saveDirectory);
        VoxeliteEngine engine = VoxeliteEngine.builder()
            .playerStart(SPAWN_X, 16f, SPAWN_Z)
            .worldSavePath(saveDirectory.toString())
            .chunkGenerator(new Terrain(SEED))
            .chunkLoadPolicy(new NearbyChunks())
            .initialChunkRadius(VIEW_RADIUS)
            .chunkPreloadRadius(VIEW_RADIUS)
            .build();
        engine.initialize();
        return engine;
    }

    private static final class NearbyChunks implements IChunkLoadPolicy {
        @Override
        public boolean shouldLoadToMemory(int x, int z, int playerX, int playerZ) {
            return distance(x, z, playerX, playerZ) <= VIEW_RADIUS;
        }

        @Override
        public boolean shouldKeepLoaded(int x, int z, int playerX, int playerZ) {
            return distance(x, z, playerX, playerZ) <= KEEP_RADIUS;
        }

        @Override
        public boolean shouldPregenerate(int x, int z, int playerX, int playerZ) {
            return false;
        }

        @Override
        public int getMaxLoadedChunks() {
            int diameter = 2 * KEEP_RADIUS + 1;
            return diameter * diameter;
        }

        private int distance(int x, int z, int playerX, int playerZ) {
            return Math.max(Math.abs(x - playerX), Math.abs(z - playerZ));
        }
    }
}
