package Ecom.ModelDTO;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ShippingDTOTest {

    @Test
    void testSettersAndGetters() {
        ShippingDTO shippingDTO = new ShippingDTO();
        shippingDTO.setAddress("123 Main Street");
        shippingDTO.setCity("Pune");
        shippingDTO.setState("Maharashtra");
        shippingDTO.setPostalCode("411001");

        assertEquals("123 Main Street", shippingDTO.getAddress());
        assertEquals("Pune", shippingDTO.getCity());
        assertEquals("Maharashtra", shippingDTO.getState());
        assertEquals("411001", shippingDTO.getPostalCode());
    }

    @Test
    void testEqualsAndHashCode() {
        ShippingDTO dto1 = new ShippingDTO();
        dto1.setAddress("123 Main Street");
        dto1.setCity("Pune");
        dto1.setState("Maharashtra");
        dto1.setPostalCode("411001");

        ShippingDTO dto2 = new ShippingDTO();
        dto2.setAddress("123 Main Street");
        dto2.setCity("Pune");
        dto2.setState("Maharashtra");
        dto2.setPostalCode("411001");

        assertEquals(dto1, dto2);
        assertEquals(dto1.hashCode(), dto2.hashCode());
    }

    @Test
    void testToStringContainsFields() {
        ShippingDTO shippingDTO = new ShippingDTO();
        shippingDTO.setAddress("123 Main Street");
        shippingDTO.setCity("Pune");
        shippingDTO.setState("Maharashtra");
        shippingDTO.setPostalCode("411001");

        String toStringResult = shippingDTO.toString();
        assertTrue(toStringResult.contains("123 Main Street"));
        assertTrue(toStringResult.contains("Pune"));
        assertTrue(toStringResult.contains("Maharashtra"));
        assertTrue(toStringResult.contains("411001"));
    }

    @Test
    void testDefaultValues() {
        ShippingDTO shippingDTO = new ShippingDTO();
        assertNull(shippingDTO.getAddress());
        assertNull(shippingDTO.getCity());
        assertNull(shippingDTO.getState());
        assertNull(shippingDTO.getPostalCode());
    }
}
