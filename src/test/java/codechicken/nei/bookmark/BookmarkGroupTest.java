package codechicken.nei.bookmark;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import codechicken.nei.BookmarkPanel.BookmarkViewMode;
import codechicken.nei.recipe.Recipe.RecipeId;

@DisplayName("Bookmark group")
class BookmarkGroupTest {

    @Test
    @DisplayName("toggleViewMode switches between DEFAULT and TODO_LIST")
    void toggleViewModeSwitchesModes() {
        final BookmarkGroup group = new BookmarkGroup(BookmarkViewMode.DEFAULT);

        group.toggleViewMode();
        assertEquals(BookmarkViewMode.TODO_LIST, group.viewMode);

        group.toggleViewMode();
        assertEquals(BookmarkViewMode.DEFAULT, group.viewMode);
    }

    @Test
    @DisplayName("setCraftingMode keeps existing RecipeChainDetails when enabled twice")
    void setCraftingModeIsIdempotent() {
        final BookmarkGroup group = new BookmarkGroup(BookmarkViewMode.DEFAULT, true);
        final RecipeChainDetails initial = group.crafting;

        assertNotNull(initial);
        group.setCraftingMode(true);
        assertSame(initial, group.crafting);

        group.setCraftingMode(false);
        assertNull(group.crafting);
    }

    @Test
    @DisplayName("toggleCollapsedState flips the collapsed flag")
    void toggleCollapsedStateFlipsFlag() {
        final BookmarkGroup group = new BookmarkGroup(BookmarkViewMode.DEFAULT);

        assertFalse(group.collapsed);
        group.toggleCollapsedState();
        assertTrue(group.collapsed);
        group.toggleCollapsedState();
        assertFalse(group.collapsed);
    }

    @Test
    @DisplayName("toggleCollapsedRecipe adds and removes the recipe id")
    void toggleCollapsedRecipeTogglesMembership() {
        final BookmarkGroup group = new BookmarkGroup(BookmarkViewMode.DEFAULT);
        final RecipeId recipeId = mock(RecipeId.class);

        group.toggleCollapsedRecipe(recipeId);
        assertTrue(group.collapsedRecipes.contains(recipeId));

        group.toggleCollapsedRecipe(recipeId);
        assertFalse(group.collapsedRecipes.contains(recipeId));
    }

    @Test
    @DisplayName("copy preserves the view mode")
    void copyPreservesViewMode() {
        final BookmarkGroup group = new BookmarkGroup(BookmarkViewMode.TODO_LIST, true);
        final BookmarkGroup copy = group.copy();

        assertEquals(BookmarkViewMode.TODO_LIST, copy.viewMode);
        assertNull(copy.crafting);
        assertFalse(copy.collapsed);
    }

}
