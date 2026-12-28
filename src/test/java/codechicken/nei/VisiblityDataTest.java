package codechicken.nei;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Visibility data")
class VisiblityDataTest {

    @Test
    @DisplayName("hiding NEI disables widgets, utility buttons, item section and all panels")
    void hidingNeiCascadesToAllDependentFlags() {
        final VisiblityData data = new VisiblityData();
        data.showNEI = false;

        data.translateDependancies();

        assertFalse(data.showWidgets);
        assertFalse(data.showItemSection);
        assertFalse(data.showUtilityButtons);
        assertFalse(data.showBookmarkPanel);
        assertFalse(data.showSubsetDropdown);
        assertFalse(data.showSearchSection);
        assertFalse(data.showItemPanel);
        assertTrue(data.enableDeleteMode);
    }

    @Test
    @DisplayName("hiding widgets disables item section and utility buttons while keeping showNEI")
    void hidingWidgetsCascadesToItemSection() {
        final VisiblityData data = new VisiblityData();
        data.showWidgets = false;

        data.translateDependancies();

        assertTrue(data.showNEI);
        assertFalse(data.showItemSection);
        assertFalse(data.showUtilityButtons);
        assertFalse(data.showBookmarkPanel);
        assertFalse(data.showSubsetDropdown);
        assertFalse(data.showSearchSection);
        assertFalse(data.showItemPanel);
    }

    @Test
    @DisplayName("hiding item section keeps utility buttons visible")
    void hidingItemSectionKeepsUtilityButtons() {
        final VisiblityData data = new VisiblityData();
        data.showItemSection = false;

        data.translateDependancies();

        assertTrue(data.showNEI);
        assertTrue(data.showWidgets);
        assertTrue(data.showUtilityButtons);
        assertFalse(data.showBookmarkPanel);
        assertFalse(data.showSubsetDropdown);
        assertFalse(data.showSearchSection);
        assertFalse(data.showItemPanel);
    }

}
