package Ecom.ModelDTO;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class UserDTOTest {

    private Validator validator;
    private UserDTO userDTO;

    @BeforeEach
    void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();

        userDTO = new UserDTO();
        userDTO.setNewPassword("secure123"); // valid password
    }

    @Test
    void validUserDTO_NoViolations() {
        Set<ConstraintViolation<UserDTO>> violations = validator.validate(userDTO);
        assertTrue(violations.isEmpty(), "Expected no validation errors for valid UserDTO");
    }

    @Test
    void newPasswordIsNull_ShouldFailValidation() {
        userDTO.setNewPassword(null);
        Set<ConstraintViolation<UserDTO>> violations = validator.validate(userDTO);
        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getMessage().contains("New password Can not be Null")));
    }

    @Test
    void newPasswordIsBlank_ShouldFailValidation() {
        userDTO.setNewPassword(" ");
        Set<ConstraintViolation<UserDTO>> violations = validator.validate(userDTO);
        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getMessage().contains("New password can not be Blank")));
    }

    @Test
    void newPasswordTooShort_ShouldFailValidation() {
        userDTO.setNewPassword("123"); // less than 5 chars
        Set<ConstraintViolation<UserDTO>> violations = validator.validate(userDTO);
        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getMessage().contains("size must be between 5 and 10")));
    }

    @Test
    void newPasswordTooLong_ShouldFailValidation() {
        userDTO.setNewPassword("verylongpassword"); // more than 10 chars
        Set<ConstraintViolation<UserDTO>> violations = validator.validate(userDTO);
        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getMessage().contains("size must be between 5 and 10")));
    }
}
