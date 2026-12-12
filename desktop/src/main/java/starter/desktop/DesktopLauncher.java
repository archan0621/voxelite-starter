package starter.desktop;

import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;

public final class DesktopLauncher {
    private DesktopLauncher() {
    }

    public static void main(String[] args) {
        var config = new Lwjgl3ApplicationConfiguration();
        config.setTitle("Voxelite Starter");
        config.setWindowedMode(1100, 680);
        config.useVsync(true);
        config.disableAudio(true);
        new Lwjgl3Application(new StarterGame(), config);
    }
}
