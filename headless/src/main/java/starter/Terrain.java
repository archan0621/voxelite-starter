package starter;

import kr.co.voxelite.world.Chunk;
import kr.co.voxelite.world.IChunkGenerator;
import kr.co.voxelite.world.SimplexNoise;

/** The starter's block IDs and deterministic terrain recipe. */
public final class Terrain implements IChunkGenerator {
    public static final int MEADOW = 0;
    public static final int EARTH = 1;
    public static final int LIMESTONE = 2;
    public static final int AMBER = 3;

    private final SimplexNoise noise;

    public Terrain(long seed) {
        noise = new SimplexNoise(seed);
    }

    @Override
    public void generateChunk(Chunk chunk, int defaultBlockType) {
        int originX = chunk.getCoord().x * Chunk.CHUNK_SIZE;
        int originZ = chunk.getCoord().z * Chunk.CHUNK_SIZE;
        for (int x = 0; x < Chunk.CHUNK_SIZE; x++) {
            for (int z = 0; z < Chunk.CHUNK_SIZE; z++) {
                int surface = heightAt(originX + x, originZ + z);
                for (int y = 0; y <= surface; y++) {
                    chunk.addBlockLocal(x, y, z, materialAt(y, surface));
                }
            }
        }
    }

    int heightAt(int x, int z) {
        double broad = noise.noise(x / 42.0, z / 42.0);
        double detail = noise.noise(x / 15.0 + 17, z / 15.0 - 9);
        return (int) Math.floor(8 + 7 * broad + 2 * detail);
    }

    private int materialAt(int y, int surface) {
        if (y == surface && y < 12) {
            return MEADOW;
        }
        if (y >= surface - 2 && surface < 12) {
            return EARTH;
        }
        return LIMESTONE;
    }
}
