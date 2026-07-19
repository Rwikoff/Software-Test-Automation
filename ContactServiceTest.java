package contact_service;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

/**
 * Unit tests for the ContactService class.
 * Ensures that the in-memory data structure correctly manages Contact objects,
 * maintains ID uniqueness, and handles partial updates as required.
 */
public class ContactServiceTest {

	// --- ADDING CONTACTS ---
	
	@Test
    @DisplayName("Verify that a valid contact can be added and retrieved")
    void testAddContact() {
        ContactService service = new ContactService();
        Contact contact = new Contact("12345", "John", "Doe", "1234567890", "123 Main St");
        
        service.addContact(contact);
        
        assertNotNull(service.getContact("12345"));
        assertEquals(contact, service.getContact("12345"));
    }
    
	@Test
    @DisplayName("Verify that adding a duplicate ID throws an exception")
    void testDuplicateId() {
        ContactService service = new ContactService();
        Contact contact1 = new Contact("ID001", "John", "Doe", "1234567890", "Address");
        Contact contact2 = new Contact("ID001", "Jane", "Smith", "1112223333", "Other Ave");
        
        service.addContact(contact1);
        
        // Requirement: Service shall be able to add contacts with unique ID
        assertThrows(IllegalArgumentException.class, () -> {
            service.addContact(contact2);
        });
    }
    
    // --- DELETING CONTACTS ---
    
	@Test
    @DisplayName("Verify that a contact can be successfully deleted")
    void testDeleteContact() {
        ContactService service = new ContactService();
        Contact contact = new Contact("123", "John", "Doe", "1234567890", "Address");
        service.addContact(contact);
        
        service.deleteContact("123");
        
        // Verify deletion by checking for null
        assertNull(service.getContact("123"));
    }
    
	@Test
    @DisplayName("Verify that deleting a non-existent ID throws an exception")
    void testDeleteContactNotFound() {
        ContactService service = new ContactService();
        assertThrows(IllegalArgumentException.class, () -> {
            service.deleteContact("999");
        });
    }
    
 	// --- UPDATING CONTACTS ---
    
	@Test
    @DisplayName("Verify selective updates (partial null parameters)")
    void testUpdateContactSuccess() {
        ContactService service = new ContactService();
        Contact contact = new Contact("12345", "John", "Doe", "1234567890", "123 Main");
        service.addContact(contact);
        
        // Only update First Name and Phone. 
        service.updateContact("12345", "Jane", null, "0000000000", null);
        
        assertAll("Selective Update Verification",
            () -> assertEquals("Jane", contact.getFirstName()),
            () -> assertEquals("0000000000", contact.getPhone()),
            () -> assertEquals("Doe", contact.getLastName(), "Last name should remain unchanged"),
            () -> assertEquals("123 Main", contact.getAddress(), "Address should remain unchanged")
        );
    }
    
	@Test
    @DisplayName("Verify update fails for non-existent ID")
    void testUpdateContactNotFound() {
        ContactService service = new ContactService();
        assertThrows(IllegalArgumentException.class, () -> {
            service.updateContact("999", "Jane", "Doe", "1234567890", "Address");
        });
    }
    
	@Test
    @DisplayName("Verify update fails if new data violates length constraints")
    void testUpdateContactInvalidData() {
        ContactService service = new ContactService();
        Contact contact = new Contact("123", "John", "Doe", "1234567890", "Address");
        service.addContact(contact);
        
        // Updating with a first name > 10 chars
        assertThrows(IllegalArgumentException.class, () -> {
            service.updateContact("123", "Christopher-Too-Long", null, null, null);
        });
    }
    
	@Test
    @DisplayName("Verify full update of all updatable fields")
    void testUpdateContactAllFields() {
        ContactService service = new ContactService();
        Contact contact = new Contact("123", "John", "Doe", "1234567890", "123 Main St");
        service.addContact(contact);
        
        service.updateContact("123", "Jane", "Smith", "0000000000", "456 New Ave");
        
        assertAll("Full Update Verification",
            () -> assertEquals("Jane", contact.getFirstName()),
            () -> assertEquals("Smith", contact.getLastName()),
            () -> assertEquals("0000000000", contact.getPhone()),
            () -> assertEquals("456 New Ave", contact.getAddress())
        );
    }
    
	// --- SERVICE INTEGRITY ---

    @Test
    @DisplayName("Verify that operations on one contact do not affect others")
    void testServiceIntegrity() {
        ContactService service = new ContactService();
        Contact c1 = new Contact("1", "John", "Doe", "1234567890", "Address 1");
        Contact c2 = new Contact("2", "Jane", "Doe", "0987654321", "Address 2");
        
        service.addContact(c1);
        service.addContact(c2);
        
        // Delete contact 1
        service.deleteContact("1");
        assertNull(service.getContact("1"));
        
        // Prove contact 2 is still there and untouched
        assertNotNull(service.getContact("2"));
        service.updateContact("2", "Janet", null, null, null);
        assertEquals("Janet", service.getContact("2").getFirstName());
    }
}