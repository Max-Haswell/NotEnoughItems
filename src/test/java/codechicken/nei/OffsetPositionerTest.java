package codechicken.nei;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;

import java.util.ArrayList;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Offset positioner")
class OffsetPositionerTest {

    @Test
    @DisplayName("shifts every PositionedStack by the configured offsets and returns the same list")
    void shiftsAllStacksByOffset() {
        final OffsetPositioner positioner = new OffsetPositioner(10, -5);
        final PositionedStack first = mock(PositionedStack.class);
        first.relx = 1;
        first.rely = 2;
        final PositionedStack second = mock(PositionedStack.class);
        second.relx = 20;
        second.rely = 15;

        final ArrayList<PositionedStack> stacks = new ArrayList<>();
        stacks.add(first);
        stacks.add(second);

        final ArrayList<PositionedStack> result = positioner.positionStacks(stacks);

        assertSame(stacks, result);
        assertEquals(11, first.relx);
        assertEquals(-3, first.rely);
        assertEquals(30, second.relx);
        assertEquals(10, second.rely);
    }

    @Test
    @DisplayName("handles an empty list without error")
    void handlesEmptyList() {
        final OffsetPositioner positioner = new OffsetPositioner(5, 5);
        final ArrayList<PositionedStack> stacks = new ArrayList<>();

        final ArrayList<PositionedStack> result = positioner.positionStacks(stacks);

        assertSame(stacks, result);
        assertEquals(0, result.size());
    }

}
