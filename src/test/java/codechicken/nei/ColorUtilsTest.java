package codechicken.nei;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Color utilities")
class ColorUtilsTest {

    @Test
    @DisplayName("rgb colors include full alpha")
    void rgbColorsAreOpaque() {
        assertEquals(0xFF404040, ColorUtils.textGray.getColor());
        assertEquals(0xFFFFFFFF, ColorUtils.recipeTitle.getColor());
        assertEquals(0xFFFF55 | 0xFF000000, ColorUtils.recipeTitleHover.getColor());
    }

    @Test
    @DisplayName("argb colors preserve their alpha channel")
    void argbColorsPreserveAlpha() {
        assertEquals(0x30000000, ColorUtils.recipeTitleBG.getColor());
        assertEquals(0xFFFFFFFF, ColorUtils.buttonIconNormal.getColor());
        assertEquals(0xFF888888, ColorUtils.craftingTreeLine.getColor());
    }

}
