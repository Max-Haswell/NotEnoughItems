package codechicken.nei.bookmark.tree;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Collections;
import java.util.Set;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import codechicken.nei.bookmark.BookmarkItem;
import codechicken.nei.recipe.Recipe.RecipeId;

@DisplayName("Crafting tree graph")
class CraftingTreeGraphTest {

    private static void setField(Object target, String name, Object value) {
        try {
            final Field field = target.getClass().getDeclaredField(name);
            field.setAccessible(true);
            field.set(target, value);
        } catch (ReflectiveOperationException e) {
            throw new AssertionError("Failed to set field " + name, e);
        }
    }

    @Test
    @DisplayName("rebuild populates roots, items, missing caches and calls math.refresh()")
    void rebuildPopulatesCaches() {
        final CraftingTreeMath math = mock(CraftingTreeMath.class);
        final ItemTreeSlot root = mock(ItemTreeSlot.class);
        final ItemTreeSlot childMissing = mock(ItemTreeSlot.class);
        final ItemTreeSlot childSatisfied = mock(ItemTreeSlot.class);
        setField(childMissing, "leftAmount", 3L);
        setField(childSatisfied, "leftAmount", 0L);

        setField(math, "rootSlots", Collections.singletonList(root));
        setField(math, "items", Arrays.asList(root, childMissing, childSatisfied));
        setField(math, "parentOf", Collections.singletonMap(childMissing, root));
        setField(math, "childrenOf", Collections.singletonMap(root, Arrays.asList(childMissing, childSatisfied)));

        final CraftingTreeGraph graph = new CraftingTreeGraph();
        graph.rebuild(math);

        verify(math).refresh();
        assertEquals(1, graph.roots.size());
        assertEquals(3, graph.items.size());
        assertTrue(graph.subtreeMissingCache.contains(root));
        assertTrue(graph.subtreeMissingCache.contains(childMissing));
        assertFalse(graph.subtreeMissingCache.contains(childSatisfied));
        assertTrue(graph.childrenNeedCraftingCache.contains(root));
    }

    @Test
    @DisplayName("collectUnusedRecipes returns a sole recipe and its exclusive subtree")
    void collectUnusedRecipesReturnsExclusiveSubtree() {
        final RecipeId rRoot = mock(RecipeId.class);
        final RecipeId rChild = mock(RecipeId.class);
        final RecipeId rParent = mock(RecipeId.class);

        final BookmarkItem parentItem = mock(BookmarkItem.class);
        parentItem.recipeId = rParent;
        final BookmarkItem rootItem = mock(BookmarkItem.class);
        rootItem.recipeId = rRoot;
        final BookmarkItem childItem = mock(BookmarkItem.class);
        childItem.recipeId = rChild;

        final ItemTreeSlot edge1 = mock(ItemTreeSlot.class);
        setField(edge1, "ingrItem", parentItem);
        setField(edge1, "prefItem", rootItem);

        final ItemTreeSlot edge2 = mock(ItemTreeSlot.class);
        setField(edge2, "ingrItem", rootItem);
        setField(edge2, "prefItem", childItem);

        final CraftingTreeGraph graph = new CraftingTreeGraph();
        graph.items.add(edge1);
        graph.items.add(edge2);

        final Set<RecipeId> unused = graph.collectUnusedRecipes(edge1);
        assertTrue(unused.contains(rRoot));
        assertTrue(unused.contains(rChild));
        assertEquals(2, unused.size());
    }

}
