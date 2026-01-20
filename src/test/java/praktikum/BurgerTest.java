package praktikum;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

public class BurgerTest {

    private Burger burger;
    private Bun bun;
    private Ingredient ingredient1;
    private Ingredient ingredient2;

    @Before
    public void setUp() {
        burger = new Burger();

        bun = mock(Bun.class);
        when(bun.getName()).thenReturn("Black Bun");
        when(bun.getPrice()).thenReturn(100.0f);

        ingredient1 = mock(Ingredient.class);
        when(ingredient1.getName()).thenReturn("Cheese");
        when(ingredient1.getPrice()).thenReturn(50.0f);
        when(ingredient1.getType()).thenReturn(IngredientType.FILLING);

        ingredient2 = mock(Ingredient.class);
        when(ingredient2.getName()).thenReturn("Sauce");
        when(ingredient2.getPrice()).thenReturn(20.0f);
        when(ingredient2.getType()).thenReturn(IngredientType.SAUCE);
    }

    @Test
    public void setBuns_shouldSetBun() {
        burger.setBuns(bun);
        assertSame(bun, burger.bun);
    }

    @Test
    public void addIngredient_shouldAddIngredientToList() {
        burger.addIngredient(ingredient1);

        assertEquals(1, burger.ingredients.size());
        assertSame(ingredient1, burger.ingredients.get(0));
    }

    @Test
    public void removeIngredient_shouldRemoveIngredientByIndex() {
        burger.addIngredient(ingredient1);
        burger.addIngredient(ingredient2);

        burger.removeIngredient(0);

        assertEquals(1, burger.ingredients.size());
        assertSame(ingredient2, burger.ingredients.get(0));
    }

    @Test
    public void moveIngredient_shouldMoveIngredientToNewIndex() {
        burger.addIngredient(ingredient1);
        burger.addIngredient(ingredient2);

        burger.moveIngredient(0, 1);

        assertSame(ingredient2, burger.ingredients.get(0));
        assertSame(ingredient1, burger.ingredients.get(1));
    }

    @Test
    public void getPrice_shouldReturnOnlyBunPriceX2_whenNoIngredients() {
        burger.setBuns(bun);

        float price = burger.getPrice();

        assertEquals(200.0f, price, 0.0001f);
        verify(bun, times(1)).getPrice();
        verifyNoMoreInteractions(bun);
    }

    @Test
    public void getPrice_shouldReturnBunPriceX2PlusIngredientsSum_whenHasIngredients() {
        burger.setBuns(bun);
        burger.addIngredient(ingredient1);
        burger.addIngredient(ingredient2);

        float price = burger.getPrice();

        assertEquals(270.0f, price, 0.0001f);
        verify(bun, times(1)).getPrice();
        verify(ingredient1, times(1)).getPrice();
        verify(ingredient2, times(1)).getPrice();
    }

    @Test
    public void getReceipt_shouldContainCorrectData_whenNoIngredients() {
        burger.setBuns(bun);

        String receipt = burger.getReceipt();

        // булка должна быть и сверху, и снизу
        assertEquals(2, countOccurrences(receipt, "(==== Black Bun ====)"));

        // ингредиентов нет — строк ингредиентов быть не должно
        assertFalse(receipt.contains("= filling"));
        assertFalse(receipt.contains("= sauce"));

        assertTrue(receipt.contains("Price: 200"));
    }

    @Test
    public void getReceipt_shouldContainCorrectData_whenHasIngredients() {
        burger.setBuns(bun);
        burger.addIngredient(ingredient1);
        burger.addIngredient(ingredient2);

        String receipt = burger.getReceipt();

        assertEquals(2, countOccurrences(receipt, "(==== Black Bun ====)"));

        assertTrue(receipt.contains("= filling Cheese ="));
        assertTrue(receipt.contains("= sauce Sauce ="));

        assertTrue(receipt.contains("Price: 270"));
    }

    private int countOccurrences(String text, String sub) {
        int count = 0;
        int idx = 0;
        while ((idx = text.indexOf(sub, idx)) != -1) {
            count++;
            idx += sub.length();
        }
        return count;
    }
}
