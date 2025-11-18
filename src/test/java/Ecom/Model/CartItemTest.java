package Ecom.Model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CartItemTest {

    @Test
    void testSettersAndGetters() {
        CartItem cartItem = new CartItem();
        Cart cart = new Cart();
        Product product = new Product();

        cartItem.setCartItemId(1);
        cartItem.setCart(cart);
        cartItem.setProduct(product);
        cartItem.setQuantity(3);

        assertEquals(1, cartItem.getCartItemId());
        assertEquals(cart, cartItem.getCart());
        assertEquals(product, cartItem.getProduct());
        assertEquals(3, cartItem.getQuantity());
    }

    @Test
    void testEqualsAndHashCode() {
        CartItem item1 = new CartItem();
        item1.setCartItemId(1);
        item1.setQuantity(3);

        CartItem item2 = new CartItem();
        item2.setCartItemId(1);
        item2.setQuantity(3);

        assertEquals(item1, item2);
        assertEquals(item1.hashCode(), item2.hashCode());
    }

    @Test
    void testToStringContainsFields() {
        CartItem cartItem = new CartItem();
        cartItem.setCartItemId(1);
        cartItem.setQuantity(3);

        String toStringResult = cartItem.toString();
        assertTrue(toStringResult.contains("1"));
        assertTrue(toStringResult.contains("3"));
    }

    @Test
    void testDefaultValues() {
        CartItem cartItem = new CartItem();
        assertNull(cartItem.getCartItemId());
        assertNull(cartItem.getCart());
        assertNull(cartItem.getProduct());
        assertNull(cartItem.getQuantity());
    }

    @Test
    void testRelationshipAssignment() {
        Cart cart = new Cart();
        Product product = new Product();
        CartItem cartItem = new CartItem();

        cartItem.setCart(cart);
        cartItem.setProduct(product);

        assertSame(cart, cartItem.getCart());
        assertSame(product, cartItem.getProduct());
    }
}
