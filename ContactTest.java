package contact_service;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

/**
 * Unit tests for the Contact class.
 * Validates all business rules including character limits and nullability 
 * for ID, names, phone number, and address using boundary value analysis.
 */
class ContactTest {

	// --- CONSTRUCTOR & SUCCESS CASES ---

	/**
	 * Verifies that a contact object is correctly initialized when all 
	 * parameters meet valid length and non-null requirements.
	 */
	@Test
    @DisplayName("Verify successful creation with all valid inputs")
    void testContactClassSuccess() {
        Contact contact = new Contact("12345", "John", "Doe", "1234567890", "123 Main");
        assertAll("Contact State",
            () -> assertEquals("12345", contact.getContactId()),
            () -> assertEquals("John", contact.getFirstName()),
            () -> assertEquals("Doe", contact.getLastName()),
            () -> assertEquals("1234567890", contact.getPhone()),
            () -> assertEquals("123 Main", contact.getAddress())
        );
    }

    // --- CONTACT ID VALIDATION ---
    
	@Test
    @DisplayName("Boundary Test: ID at exactly 10 characters should pass")
    void testContactIdExactlyTen() {
        Contact contact = new Contact("1234567890", "John", "Doe", "1234567890", "Address");
        assertEquals("1234567890", contact.getContactId());
    }
    
    @Test
    @DisplayName("Error Test: ID too long should fail")
    void testContactIdTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345678901", "John", "Doe", "1234567890", "Address");
        });
    }

    @Test
    @DisplayName("Error Test: Null ID should fail")
    void testContactIdNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(null, "John", "Doe", "1234567890", "Address");
        });
    }

    // --- FIRST NAME VALIDATION ---
    
    @Test
    @DisplayName("Error Test: First name > 10 chars should fail")
    void testFirstNameTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Christopher", "Doe", "1234567890", "Address");
        });
    }
    
    @Test
    @DisplayName("Boundary Test: First name at exactly 10 chars should pass")
    void testFirstNameExactlyTen() {
    	Contact contact = new Contact("12345", "1234567890", "Doe", "1234567890", "Address");
    	assertEquals("1234567890", contact.getFirstName());
    }

    @Test
    @DisplayName("Error Test: Null first name should fail")
    void testFirstNameNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", null, "Doe", "1234567890", "Address");
        });
    }
    
    // --- LAST NAME VALIDATION ---
    
    @Test
    @DisplayName("Boundary Test: Last name at exactly 10 chars should pass")
    void testLastNameExactlyTen() {
    	Contact contact = new Contact("12345", "John", "1234567890", "1234567890", "Address");
    	assertEquals("1234567890", contact.getLastName());
    }
    
    @Test
    @DisplayName("Error Test: Last name > 10 chars should fail")
    void testLastNameTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "John", "Christopher", "1234567890", "Address");
        });
    }
    
    @Test
    @DisplayName("Error Test: Null last name should fail")
    void testLastNameNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "John", null, "1234567890", "Address");
        });
    }
    
    // --- PHONE NUMBER VALLIDATION ---
    
    @Test
    @DisplayName("Error Test: Phone < 10 digits should fail")
    void testContactPhoneTooShort() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "John", "Doe", "12345", "Address"); 
        });
    }
    
    @Test
    @DisplayName("Error Test: Phone > 10 digits should fail")
    void testContactPhoneTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "John", "Doe", "12345678901", "Address"); 
        });
    }
    
    @Test
    @DisplayName("Error Test: Null phone number should fail")
    void testContactPhoneNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "John", "Doe", null, "Address");
        });
    }
    
    // --- ADDRESS VALIDATION ---
    
    @Test
    @DisplayName("Boundary Test: Address at exactly 30 chars should pass")
    void testContactAddressExactlyThirty() {
    	String thirtyCharAddress = "123456789012345678901234567890";
    	Contact contact = new Contact("12345", "John", "Doe", "1234567890", thirtyCharAddress);
    	assertEquals(thirtyCharAddress, contact.getAddress());
    }
    
    @Test
    @DisplayName("Error Test: Address > 30 chars should fail")
    void testContactAddressTooLong() {
    	assertThrows(IllegalArgumentException.class, () -> {
    		new Contact("12345", "John", "Doe", "1234567890", "123 Northwest International Boulevard");
    	});
    }
    
    @Test
    @DisplayName("Error Test: Null address should fail")
    void testContactAddressNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "John", "Doe", "1234567890", null);
        });
    }
    
    // --- SETTER VALIDATION TESTS ---
    
    @Test
    @DisplayName("Verify setter: valid first name update")
    void testSetFirstNameShorterSuccess() {
        Contact contact = new Contact("12345", "John", "Doe", "1234567890", "Address");
        contact.setFirstName("Jane");
        assertEquals("Jane", contact.getFirstName());
    }
    
    @Test
    @DisplayName("Verify setter: first name exactly 10 chars")
    void testSetFirstNameExactlySuccess() {
        Contact contact = new Contact("12345", "John", "Doe", "1234567890", "Address");
        contact.setFirstName("1234567890");
        assertEquals("1234567890", contact.getFirstName());
    }
    
    @Test
    @DisplayName("Verify setter error: first name too long")
    void testSetFirstNameLongInvalid() {
        Contact contact = new Contact("12345", "John", "Doe", "1234567890", "Address");
        assertThrows(IllegalArgumentException.class, () -> {
            contact.setFirstName("ThisNameIsWayTooLongForTheSystem");
        });
    }
    
    @Test
    @DisplayName("Verify setter error: first name null")
    void testSetFirstNameNullInvalid() {
        Contact contact = new Contact("12345", "John", "Doe", "1234567890", "Address");
        assertThrows(IllegalArgumentException.class, () -> {
            contact.setFirstName(null);
        });
    }
    
    @Test
    @DisplayName("Verify setter: valid last name update")
    void testSetLastNameShorterSuccess() {
        Contact contact = new Contact("12345", "John", "Doe", "1234567890", "Address");
        contact.setLastName("Dane");
        assertEquals("Dane", contact.getLastName());
    }
    
    @Test
    @DisplayName("Verify setter: last name exactly 10 chars")
    void testSetLastNameExactlySuccess() {
        Contact contact = new Contact("12345", "John", "Doe", "1234567890", "Address");
        contact.setLastName("1234567890");
        assertEquals("1234567890", contact.getLastName());
    }
    
    @Test
    @DisplayName("Verify setter error: last name too long")
    void testSetLastNameLongerInvalid() {
        Contact contact = new Contact("12345", "John", "Doe", "1234567890", "Address");
        assertThrows(IllegalArgumentException.class, () -> {
            contact.setLastName("ThisNameIsWayTooLongForTheSystem");
        });
    }
    
    @Test
    @DisplayName("Verify setter error: last name null")
    void testSetLastNameNullInvalid() {
        Contact contact = new Contact("12345", "John", "Doe", "1234567890", "Address");
        assertThrows(IllegalArgumentException.class, () -> {
            contact.setLastName(null);
        });
    }
    
    @Test
    @DisplayName("Verify setter: valid phone update")
    void testSetPhoneSuccess() {
        Contact contact = new Contact("12345", "John", "Doe", "1234567890", "Address");
        contact.setPhone("0000000000");
        assertEquals("0000000000", contact.getPhone());
    }
    
    @Test
    @DisplayName("Verify setter error: phone too long")
    void testSetPhoneLongInvalid() {
        Contact contact = new Contact("12345", "John", "Doe", "1234567890", "Address");
        assertThrows(IllegalArgumentException.class, () -> {
            contact.setPhone("ThisNameIsWayTooLongForTheSystem");
        });
    }
    
    @Test
    @DisplayName("Verify setter error: phone too short")
    void testSetPhoneShortInvalid() {
        Contact contact = new Contact("12345", "John", "Doe", "1234567890", "Address");
        assertThrows(IllegalArgumentException.class, () -> {
            contact.setPhone("12345");
        });
    }
    
    @Test
    @DisplayName("Verify setter error: phone null")
    void testSetPhoneNullInvalid() {
        Contact contact = new Contact("12345", "John", "Doe", "1234567890", "Address");
        assertThrows(IllegalArgumentException.class, () -> {
            contact.setPhone(null);
        });
    }
    
    @Test
    @DisplayName("Verify setter: valid address update")
    void testSetAddressShorterSuccess() {
    	Contact contact = new Contact("12345", "John", "Doe", "1234567890", "Address");
    	contact.setAddress("123 Main");
    	assertEquals("123 Main", contact.getAddress());
    }
    
    @Test
    @DisplayName("Verify setter: address exactly 30 chars")
    void testSetAddressExactlySuccess() {
    	Contact contact = new Contact("12345", "John", "Doe", "1234567890", "Address");
    	contact.setAddress("123456789012345678901234567890");
    	assertEquals("123456789012345678901234567890", contact.getAddress());
    }
    
    @Test
    @DisplayName("Verify setter error: address too long")
    void testSetAddressLongInvalid() {
        Contact contact = new Contact("12345", "John", "Doe", "1234567890", "Address");
        assertThrows(IllegalArgumentException.class, () -> {
            contact.setAddress("ThisNameIsWayTooLongForTheSystem");
        });
    }
    
    @Test
    @DisplayName("Verify setter error: address null")
    void testSetAddressNullInvalid() {
        Contact contact = new Contact("12345", "John", "Doe", "1234567890", "Address");
        assertThrows(IllegalArgumentException.class, () -> {
            contact.setAddress(null);
        });
    }    
}