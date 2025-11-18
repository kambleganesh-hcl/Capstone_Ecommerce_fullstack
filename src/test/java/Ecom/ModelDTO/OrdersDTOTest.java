package Ecom.ModelDTO;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class OrdersDTOTest {

    @Test
    void testSettersAndGetters() {
        OrdersDTO ordersDTO = new OrdersDTO();
        ordersDTO.setOrderId(1001);
        ordersDTO.setStatus("CONFIRMED");
        ordersDTO.setOrderDate("2025-11-13");
        ordersDTO.setOrderAmount(1500.75);
        ordersDTO.setPaymentStatus("PAID");

        assertEquals(1001, ordersDTO.getOrderId());
        assertEquals("CONFIRMED", ordersDTO.getStatus());
        assertEquals("2025-11-13", ordersDTO.getOrderDate());
        assertEquals(1500.75, ordersDTO.getOrderAmount());
        assertEquals("PAID", ordersDTO.getPaymentStatus());
    }

    @Test
    void testEqualsAndHashCode() {
        OrdersDTO order1 = new OrdersDTO();
        order1.setOrderId(1001);
        order1.setStatus("CONFIRMED");
        order1.setOrderDate("2025-11-13");
        order1.setOrderAmount(1500.75);
        order1.setPaymentStatus("PAID");

        OrdersDTO order2 = new OrdersDTO();
        order2.setOrderId(1001);
        order2.setStatus("CONFIRMED");
        order2.setOrderDate("2025-11-13");
        order2.setOrderAmount(1500.75);
        order2.setPaymentStatus("PAID");

        assertEquals(order1, order2);
        assertEquals(order1.hashCode(), order2.hashCode());
    }

    @Test
    void testToStringContainsFields() {
        OrdersDTO ordersDTO = new OrdersDTO();
        ordersDTO.setOrderId(1001);
        ordersDTO.setStatus("CONFIRMED");
        ordersDTO.setOrderDate("2025-11-13");
        ordersDTO.setOrderAmount(1500.75);
        ordersDTO.setPaymentStatus("PAID");

        String toStringResult = ordersDTO.toString();
        assertTrue(toStringResult.contains("1001"));
        assertTrue(toStringResult.contains("CONFIRMED"));
        assertTrue(toStringResult.contains("2025-11-13"));
        assertTrue(toStringResult.contains("1500.75"));
        assertTrue(toStringResult.contains("PAID"));
    }

    @Test
    void testDefaultValues() {
        OrdersDTO ordersDTO = new OrdersDTO();
        assertNull(ordersDTO.getOrderId());
        assertNull(ordersDTO.getStatus());
        assertNull(ordersDTO.getOrderDate());
        assertNull(ordersDTO.getOrderAmount());
        assertNull(ordersDTO.getPaymentStatus());
    }
}

