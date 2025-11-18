package Ecom.ModelDTO;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UserSignInDetailTest {

    @Test
    void testSettersAndGetters() {
        UserSignInDetail userDetail = new UserSignInDetail();
        userDetail.setId(1);
        userDetail.setFirstName("John");
        userDetail.setLastName("Doe");
        userDetail.setSigninStatus("SUCCESS");
        userDetail.setJwtToken("sample-jwt-token");

        assertEquals(1, userDetail.getId());
        assertEquals("John", userDetail.getFirstName());
        assertEquals("Doe", userDetail.getLastName());
        assertEquals("SUCCESS", userDetail.getSigninStatus());
        assertEquals("sample-jwt-token", userDetail.getJwtToken());
    }

    @Test
    void testEqualsAndHashCode() {
        UserSignInDetail user1 = new UserSignInDetail();
        user1.setId(1);
        user1.setFirstName("John");
        user1.setLastName("Doe");
        user1.setSigninStatus("SUCCESS");
        user1.setJwtToken("sample-jwt-token");

        UserSignInDetail user2 = new UserSignInDetail();
        user2.setId(1);
        user2.setFirstName("John");
        user2.setLastName("Doe");
        user2.setSigninStatus("SUCCESS");
        user2.setJwtToken("sample-jwt-token");

        assertEquals(user1, user2);
        assertEquals(user1.hashCode(), user2.hashCode());
    }

    @Test
    void testToStringContainsFields() {
        UserSignInDetail userDetail = new UserSignInDetail();
        userDetail.setId(1);
        userDetail.setFirstName("John");
        userDetail.setLastName("Doe");
        userDetail.setSigninStatus("SUCCESS");
        userDetail.setJwtToken("sample-jwt-token");

        String toStringResult = userDetail.toString();
        assertTrue(toStringResult.contains("John"));
        assertTrue(toStringResult.contains("Doe"));
        assertTrue(toStringResult.contains("SUCCESS"));
        assertTrue(toStringResult.contains("sample-jwt-token"));
    }

    @Test
    void testDefaultValues() {
        UserSignInDetail userDetail = new UserSignInDetail();
        assertNull(userDetail.getId());
        assertNull(userDetail.getFirstName());
        assertNull(userDetail.getLastName());
        assertNull(userDetail.getSigninStatus());
        assertNull(userDetail.getJwtToken());
    }
}
