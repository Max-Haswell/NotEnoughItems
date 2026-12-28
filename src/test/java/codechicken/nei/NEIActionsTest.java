package codechicken.nei;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("NEI actions")
class NEIActionsTest {

    @BeforeEach
    void setUp() {
        NEIActions.nameActionMap.clear();
        NEIActions.canDisable.clear();
        NEIActions.init();
    }

    @Test
    @DisplayName("base resolves sub-actions to their base and returns unknown names unchanged")
    void baseResolvesActions() {
        assertEquals("time", NEIActions.base("dawn"));
        assertEquals("time", NEIActions.base("midnight"));
        assertEquals("creative", NEIActions.base("adventure"));
        assertEquals("unknown", NEIActions.base("unknown"));
    }

    @Test
    @DisplayName("smpRequired matches the registered action flags")
    void smpRequiredMatchesFlags() {
        assertTrue(NEIActions.smpRequired("magnet"));
        assertTrue(NEIActions.smpRequired("creative+"));
        assertFalse(NEIActions.smpRequired("time"));
        assertFalse(NEIActions.smpRequired("rain"));
    }

    @Test
    @DisplayName("baseActions returns only root actions")
    void baseActionsReturnsOnlyRoots() {
        final List<String> roots = NEIActions.baseActions();

        assertTrue(roots.contains("time"));
        assertTrue(roots.contains("creative"));
        assertFalse(roots.contains("dawn"));
        assertFalse(roots.contains("adventure"));
    }

    @Test
    @DisplayName("init registers disableable time and weather actions")
    void initRegistersDisableableActions() {
        assertTrue(NEIActions.canDisable.contains("dawn"));
        assertTrue(NEIActions.canDisable.contains("rain"));
        assertFalse(NEIActions.canDisable.contains("magnet"));
    }

}
