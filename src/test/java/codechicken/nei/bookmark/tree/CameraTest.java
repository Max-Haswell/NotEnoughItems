package codechicken.nei.bookmark.tree;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.awt.geom.Point2D;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Crafting tree camera")
class CameraTest {

    private static final float DELTA = 0.001f;

    private Camera camera(int x, int y, int w, int h) {
        final Camera camera = new Camera();
        camera.setViewport(x, y, w, h);
        return camera;
    }

    @Test
    @DisplayName("isInWidget includes the top-left corner and excludes the bottom-right edge")
    void isInWidgetBoundaries() {
        final Camera camera = camera(10, 20, 100, 50);

        assertTrue(camera.isInWidget(10, 20));
        assertTrue(camera.isInWidget(109, 69));
        assertFalse(camera.isInWidget(9, 20));
        assertFalse(camera.isInWidget(110, 20));
        assertFalse(camera.isInWidget(10, 70));
        assertFalse(camera.isInWidget(10, 19));
    }

    @Test
    @DisplayName("dragging pans the scroll position by the mouse delta divided by zoom")
    void dragPansByMouseDelta() {
        final Camera camera = camera(0, 0, 100, 50);
        camera.zoomLevel = 2.0f;

        camera.startDrag(new Point2D.Double(100, 100));
        assertTrue(camera.isDragging());

        camera.drag(new Point2D.Double(110, 105));
        assertEquals(-8 - 10 / 2f, camera.scrollX, DELTA);
        assertEquals(-8 - 5 / 2f, camera.scrollY, DELTA);

        camera.drag(new Point2D.Double(115, 105));
        assertEquals(-8 - 15 / 2f, camera.scrollX, DELTA);
        assertEquals(-8 - 5 / 2f, camera.scrollY, DELTA);

        camera.endDrag();
        assertFalse(camera.isDragging());

        camera.drag(new Point2D.Double(200, 200));
        assertEquals(-8 - 15 / 2f, camera.scrollX, DELTA);
        assertEquals(-8 - 5 / 2f, camera.scrollY, DELTA);
    }

    @Test
    @DisplayName("shift scroll pans horizontally")
    void shiftScrollPansHorizontally() {
        final Camera camera = camera(0, 0, 100, 50);

        camera.scroll(0, 0, 1, true, false);
        assertEquals(-8 - 100 / 5f, camera.scrollX, DELTA);
        assertEquals(-8, camera.scrollY, DELTA);

        camera.scroll(0, 0, -1, true, false);
        assertEquals(-8, camera.scrollX, DELTA);
    }

    @Test
    @DisplayName("plain scroll pans vertically")
    void plainScrollPansVertically() {
        final Camera camera = camera(0, 0, 100, 50);

        camera.scroll(0, 0, 1, false, false);
        assertEquals(-8, camera.scrollX, DELTA);
        assertEquals(-8 - 50 / 5f, camera.scrollY, DELTA);

        camera.scroll(0, 0, -1, false, false);
        assertEquals(-8, camera.scrollY, DELTA);
    }

    @Test
    @DisplayName("ctrl scroll zooms by the step base and clamps to the zoom limits")
    void ctrlScrollZoomsAndClamps() {
        final Camera camera = camera(0, 0, 100, 50);

        camera.scroll(0, 0, 1, false, true);
        assertEquals(1.4f, camera.zoomLevel, DELTA);

        camera.scroll(0, 0, -1, false, true);
        assertEquals(1.0f, camera.zoomLevel, DELTA);

        for (int i = 0; i < 20; i++) {
            camera.scroll(0, 0, 1, false, true);
        }
        assertEquals(8.0f, camera.zoomLevel, DELTA);

        for (int i = 0; i < 40; i++) {
            camera.scroll(0, 0, -1, false, true);
        }
        assertEquals(0.1f, camera.zoomLevel, DELTA);
    }

    @Test
    @DisplayName("centerOn puts the world point in the middle of the viewport")
    void centerOnCentersWorldPoint() {
        final Camera camera = camera(0, 0, 100, 50);

        camera.centerOn(50, 25);
        assertEquals(0, camera.scrollX, DELTA);
        assertEquals(0, camera.scrollY, DELTA);

        camera.zoomLevel = 2.0f;
        camera.centerOn(50, 25);
        assertEquals(25, camera.scrollX, DELTA);
        assertEquals(12.5f, camera.scrollY, DELTA);
    }

    @Test
    @DisplayName("clampToBounds keeps the scroll inside the tree bounds")
    void clampToBoundsClampsScroll() {
        final Camera camera = camera(0, 0, 100, 50);

        camera.scrollX = 500;
        camera.scrollY = -500;
        camera.clampToBounds(200, 200);
        assertEquals(196, camera.scrollX, DELTA);
        assertEquals(-46, camera.scrollY, DELTA);

        camera.scrollX = -500;
        camera.scrollY = 500;
        camera.clampToBounds(200, 200);
        assertEquals(-96, camera.scrollX, DELTA);
        assertEquals(196, camera.scrollY, DELTA);
    }

    @Test
    @DisplayName("toWorldPoint converts screen coordinates to world coordinates")
    void toWorldPointConvertsCoordinates() {
        final Camera camera = camera(10, 20, 100, 50);

        final Point2D world = camera.toWorldPoint(new Point2D.Double(110, 70));
        assertEquals(92, world.getX(), DELTA);
        assertEquals(42, world.getY(), DELTA);

        camera.zoomLevel = 2.0f;
        final Point2D zoomed = camera.toWorldPoint(new Point2D.Double(110, 70));
        assertEquals(42, zoomed.getX(), DELTA);
        assertEquals(17, zoomed.getY(), DELTA);
    }

    @Test
    @DisplayName("visible rows cover the viewport plus the cull margins")
    void visibleRowsCoverViewport() {
        final Camera camera = camera(0, 0, 100, 50);

        assertEquals(-56, camera.visibleRowMin());
        assertEquals(90, camera.visibleRowMax());
    }

    @Test
    @DisplayName("clamp returns the value bounded by min and max")
    void clampBoundsValue() {
        assertEquals(5, Camera.clamp(5, 0, 10), DELTA);
        assertEquals(0, Camera.clamp(-1, 0, 10), DELTA);
        assertEquals(10, Camera.clamp(11, 0, 10), DELTA);
    }

}
