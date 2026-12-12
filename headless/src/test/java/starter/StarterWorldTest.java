package starter;

import java.io.IOException;
import java.nio.file.Path;

import com.badlogic.gdx.math.Vector3;
import kr.co.voxelite.world.Chunk;
import kr.co.voxelite.world.ChunkCoord;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import static org.junit.jupiter.api.Assertions.*;

class StarterWorldTest {
    @TempDir Path save;

    @Test
    void samplesTheSameWorldCoordinatesAcrossNegativeChunkBoundaries() {
        var terrain = new Terrain(StarterWorld.SEED);
        var west = new Chunk(new ChunkCoord(-1, 0));
        var east = new Chunk(new ChunkCoord(0, 0));
        terrain.generateChunk(west, Terrain.EARTH);
        terrain.generateChunk(east, Terrain.EARTH);

        assertEquals(terrain.heightAt(-1, 0) + 0.5f,
            west.getColumnTopY(Chunk.CHUNK_SIZE - 1, 0));
        assertEquals(terrain.heightAt(0, 0) + 0.5f, east.getColumnTopY(0, 0));
        assertTrue(Math.abs(west.getColumnTopY(Chunk.CHUNK_SIZE - 1, 0)
            - east.getColumnTopY(0, 0)) <= 1f);
    }

    @Test
    void placesReadsAndRemovesABlockInAGeneratedWorld() throws IOException {
        var engine = StarterWorld.open(save);
        try {
            var position = new Vector3(8, 30, 8);
            var world = engine.getWorld();
            assertFalse(world.hasBlock(position));
            engine.addBlock(position, Terrain.AMBER);
            assertEquals(Terrain.AMBER, world.getBlockType(position));
            assertTrue(engine.removeBlock(position));
            assertFalse(world.hasBlock(position));
        } finally {
            engine.dispose();
        }
    }

    @Test
    void reloadsPlacementAndTerrainRemovalFromDisk() throws IOException {
        var engine = StarterWorld.open(save);
        var placed = new Vector3(8, 30, 8);
        var surface = new Vector3(8, new Terrain(StarterWorld.SEED).heightAt(8, 8), 8);
        try {
            assertTrue(engine.getWorld().hasBlock(surface));
            engine.addBlock(placed, Terrain.AMBER);
            assertTrue(engine.removeBlock(surface));
        } finally {
            engine.dispose();
        }

        var reopened = StarterWorld.open(save);
        try {
            assertEquals(Terrain.AMBER, reopened.getWorld().getBlockType(placed));
            assertFalse(reopened.getWorld().hasBlock(surface));
        } finally {
            reopened.dispose();
        }
    }

    @Test
    void fallsAndStopsOnTheGeneratedTerrain() throws IOException {
        var engine = StarterWorld.open(save);
        try {
            var body = engine.getPlayer();
            float surface = body.getPosition().y;
            body.setPosition(8, surface + 3, 8);
            for (int frame = 0; frame < 120; frame++) {
                engine.updatePhysics(1f / 60f);
            }
            assertTrue(body.isOnGround());
            assertEquals(surface, body.getPosition().y, 0.03f);
            assertEquals(0f, body.getVelocity().y, 0.01f);
        } finally {
            engine.dispose();
        }
    }
}
