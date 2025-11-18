package Ecom.Model;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class AddressTest {

    private Validator validator;
    private Address address;

    @BeforeEach
    void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();

        address = new Address();
        address.setAddressID(1);
        address.setFlatNo("A-101");
        address.setStreet("MG Road");
        address.setCity("Pune");
        address.setZipCode("411001");
        address.setState("MH");
    }

    @Test
    void validAddress_NoViolations() {
        Set<ConstraintViolation<Address>> violations = validator.validate(address);
        assertTrue(violations.isEmpty(), "Expected no validation errors for valid Address");
    }

    @Test
    void flatNoIsNull_ShouldFailValidation() {
        address.setFlatNo(null);
        Set<ConstraintViolation<Address>> violations = validator.validate(address);
        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getMessage().contains("flatNo Name Mandatory")));
    }

    @Test
    void streetIsBlank_ShouldFailValidation() {
        address.setStreet(" ");
        Set<ConstraintViolation<Address>> violations = validator.validate(address);
        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getMessage().contains("Street Name Mandatory")));
    }

    @Test
    void cityTooLong_ShouldFailValidation() {
        address.setCity("VeryLongCityName"); // exceeds max size of 10
        Set<ConstraintViolation<Address>> violations = validator.validate(address);
        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getMessage().contains("size must be between")));
    }

    @Test
    void zipCodeBlank_ShouldFailValidation() {
        address.setZipCode("");
        Set<ConstraintViolation<Address>> violations = validator.validate(address);
        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getMessage().contains("zipCode is Mandatory")));
    }

    @Test
    void stateTooLong_ShouldFailValidation() {
        address.setState("Maharashtra"); // exceeds max size of 10
        Set<ConstraintViolation<Address>> violations = validator.validate(address);
        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getMessage().contains("size must be between")));
    }

    @Test
    void testEqualsAndHashCode() {
        Address addr1 = new Address();
        addr1.setAddressID(1);
        addr1.setFlatNo("A-101");
        addr1.setStreet("MG Road");
        addr1.setCity("Pune");
        addr1.setZipCode("411001");
        addr1.setState("MH");

        Address addr2 = new Address();
        addr2.setAddressID(1);
        addr2.setFlatNo("A-101");
        addr2.setStreet("MG Road");
        addr2.setCity("Pune");
        addr2.setZipCode("411001");
        addr2.setState("MH");

        assertEquals(addr1, addr2);
        assertEquals(addr1.hashCode(), addr2.hashCode());
    }

    @Test
    void testToStringContainsFields() {
        String toStringResult = address.toString();
        assertTrue(toStringResult.contains("A-101"));
        assertTrue(toStringResult.contains("MG Road"));
        assertTrue(toStringResult.contains("Pune"));
        assertTrue(toStringResult.contains("411001"));
        assertTrue(toStringResult.contains("MH"));
    }

    @Test
    void testDefaultValues() {
        Address newAddress = new Address();
        assertNull(newAddress.getAddressID());
        assertNull(newAddress.getFlatNo());
        assertNull(newAddress.getStreet());
        assertNull(newAddress.getCity());
        assertNull(newAddress.getZipCode());
        assertNull(newAddress.getState());
        assertNull(newAddress.getUser());
    }
}
