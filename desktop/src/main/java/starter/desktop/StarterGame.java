package starter.desktop;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Path;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import kr.co.voxelient.engine.VoxelientEngine;
import kr.co.voxelite.engine.VoxeliteEngine;
import starter.StarterWorld;
import starter.Terrain;

final class StarterGame extends ApplicationAdapter {
    private VoxeliteEngine world;
    private VoxelientEngine client;

    @Override
    public void create() {
        try {
            world = StarterWorld.open(Path.of("world"));
        } catch (IOException error) {
            throw new UncheckedIOException("Could not open the starter world", error);
        }
        try {
            client = VoxelientEngine.builder(world)
                .textureAtlasPath("starter/blocks.png")
                .cameraPitch(-19f)
                .cameraFar(64f)
                .fogRange(0.55f, 0.95f)
                .build();
            client.initialize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        } catch (RuntimeException | Error error) {
            dispose();
            throw error;
        }
    }

    @Override
    public void render() {
        boolean hadMouse = client.getInput().isMouseLocked();
        client.update(Math.min(Gdx.graphics.getDeltaTime(), 0.05f));
        if (hadMouse && client.getInput().isMouseLocked()) {
            editSelectedBlock();
        }
        client.render();
    }

    private void editSelectedBlock() {
        var hit = client.getRaycastHit();
        if (hit == null) {
            return;
        }

        if (Gdx.input.isButtonJustPressed(Input.Buttons.LEFT)) {
            client.removeBlock(hit.getBlockPosition());
        } else if (Gdx.input.isButtonJustPressed(Input.Buttons.RIGHT)) {
            var position = hit.getPlacementPosition();
            if (!world.getWorld().hasBlock(position) && !world.getPlayer().collidesWithBlock(position)) {
                client.addBlock(position, Terrain.AMBER);
            }
        }
    }

    @Override
    public void resize(int width, int height) {
        if (width > 0 && height > 0) {
            client.resize(width, height);
        }
    }

    @Override
    public void dispose() {
        if (client != null) {
            client.dispose();
        }
        if (world != null) {
            world.dispose();
        }
    }
}
