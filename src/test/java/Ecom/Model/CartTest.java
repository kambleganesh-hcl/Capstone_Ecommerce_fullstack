package Ecom.Model;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class CartTest {

    @Test
    void testSettersAndGetters() {
        Cart cart = new Cart();
        cart.setCartId(101);
        cart.setTotalAmount(2500.75);

        assertEquals(101, cart.getCartId());
        assertEquals(2500.75, cart.getTotalAmount());
    }

    @Test
    void testCartItemsInitialization() {
        Cart cart = new Cart();
        assertNotNull(cart.getCartItems(), "Cart items list should be initialized");
        assertTrue(cart.getCartItems().isEmpty(), "Cart items list should be empty initially");
    }

    @Test
    void testAddCartItem() {
        Cart cart = new Cart();
        CartItem item = new CartItem();
        item.setCart(cart); // simulate relationship
        cart.getCartItems().add(item);

        assertEquals(1, cart.getCartItems().size());
        assertSame(cart, cart.getCartItems().get(0).getCart());
    }

    @Test
    void testEqualsAndHashCode() {
        Cart cart1 = new Cart();
        cart1.setCartId(101);
        cart1.setTotalAmount(2500.75);

        Cart cart2 = new Cart();
        cart2.setCartId(101);
        cart2.setTotalAmount(2500.75);

        assertEquals(cart1, cart2);
        assertEquals(cart1.hashCode(), cart2.hashCode());
    }

    @Test
    void testToStringContainsFields() {
        Cart cart = new Cart();
        cart.setCartId(101);
        cart.setTotalAmount(2500.75);

        String toStringResult = cart.toString();
        assertTrue(toStringResult.contains("101"));
        assertTrue(toStringResult.contains("2500.75"));
    }

    @Test
    void testDefaultValues() {
        Cart cart = new Cart();
        assertNull(cart.getCartId());
        assertNull(cart.getTotalAmount());
        assertNull(cart.getUser());
        assertNotNull(cart.getCartItems(), "Cart items should be initialized as empty list");
    }
}
