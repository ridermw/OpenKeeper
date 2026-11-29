/*
 * Copyright (C) 2014-2026 OpenKeeper
 *
 * OpenKeeper is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * OpenKeeper is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with OpenKeeper.  If not, see <http://www.gnu.org/licenses/>.
 */
package toniarts.openkeeper.utils;

import com.jme3.system.AppSettings;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.Test;
import toniarts.openkeeper.game.data.Settings;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MacSupportTest {

    @Test
    void isMacMatchesOsNameProperty() {
        boolean expected = System.getProperty("os.name").toLowerCase().contains("mac");
        assertEquals(expected, Utils.isMac());
    }

    @Test
    void macSettingsSkipWindowIconsAndUnsupportedOpenGlRenderers() {
        if (!Utils.isMac()) {
            return;
        }
        assertNull(Settings.getInstance().getAppSettings().getIcons());
        List<String> renderers = Settings.getRenderers();
        assertTrue(renderers.contains(AppSettings.LWJGL_OPENGL32));
        assertTrue(renderers.contains(AppSettings.LWJGL_OPENGL41));
        assertFalse(renderers.contains(AppSettings.LWJGL_OPENGL42));
        assertFalse(renderers.contains(AppSettings.LWJGL_OPENGL45));
    }

    @Test
    void movieMaterialDeclaresGlsl150CoreProfileSupport() throws IOException {
        String j3md = Files.readString(Path.of("assets/MatDefs/Video/MovieMaterial.j3md"));
        assertTrue(j3md.contains("VertexShader GLSL150"));
        assertTrue(j3md.contains("FragmentShader GLSL150"));

        String vert = Files.readString(Path.of("assets/Shaders/Video/MovieMaterial.vert"));
        String frag = Files.readString(Path.of("assets/Shaders/Video/MovieMaterial.frag"));
        assertTrue(vert.contains("GLSLCompat.glsllib"));
        assertTrue(frag.contains("GLSLCompat.glsllib"));
    }
}
