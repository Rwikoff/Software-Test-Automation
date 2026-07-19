package contact_service;

import java.util.HashMap;
import java.util.Map;

/**
 * Service class responsible for managing the lifecycle of Contact objects.
 * It provides an in-memory data structure to support adding, deleting, 
 * and updating contacts while ensuring unique identifiers.
 */
public class ContactService {
	
	/** * In-memory storage for contacts. 
     * Key: String Contact ID
     * Value: Contact object
     */
	private final Map<String, Contact> contactList = new HashMap<>(); //holds all the contacts
	
	/**
     * Adds a new contact to the service.
     * * @param contact The Contact object to be added.
     * @throws IllegalArgumentException if the contact is null or if the ID already exists.
     */
	public void addContact(Contact contact) {
		if (contact == null) {
            throw new IllegalArgumentException("Contact cannot be null.");
        }
		
		// Requirement: Service shall be able to add contacts with unique ID
		if (contactList.containsKey(contact.getContactId())) {
			throw new IllegalArgumentException("Duplicate Contact ID: " + contact.getContactId());
		}
		
		contactList.put(contact.getContactId(), contact);
	}
	
	/**
     * Deletes a contact from the service by its unique ID.
     * * @param contactId The unique ID of the contact to be removed.
     * @throws IllegalArgumentException if the contact ID is null or does not exist.
     */
	public void deleteContact(String contactId) {
		// Requirement: Service shall be able to delete contacts per contactId
		if (!contactList.containsKey(contactId)) {
			throw new IllegalArgumentException("Contact ID not found: " + contactId);
		}
		
		contactList.remove(contactId);		
	}
	
	/**
     * Updates fields of an existing contact found by ID.
     * Requirement: firstName, lastName, phone, and address are updatable.
     * * @param contactId The unique identifier for the contact.
     * @param firstName New first name (ignored if null).
     * @param lastName  New last name (ignored if null).
     * @param phone     New phone number (ignored if null).
     * @param address   New address (ignored if null).
     * @throws IllegalArgumentException if the ID is not found or field validation fails.
     */
	public void updateContact(String contactId, String firstName, String lastName, String phone, String address) {
		// Requirement: Service shall be able to update contact fields per contactId
		Contact contact = contactList.get(contactId);
		
		if (contact == null) {
			throw new IllegalArgumentException("Update failed: Contact ID not found.");
		}
		
		//update only the fields provided
		if (firstName != null) {
			contact.setFirstName(firstName);
		}
		
		if (lastName != null) {
			contact.setLastName(lastName);
		}
		
		if (phone != null) {
			contact.setPhone(phone);
		}
		
		if (address != null) {
			contact.setAddress(address);
		}
	}
	
	/**
     * Retrieves a contact from the collection. Primarily used for unit testing.
     * * @param contactId The ID of the contact to find.
     * @return The Contact object, or null if not found.
     */
    public Contact getContact(String contactId) {
        return contactList.get(contactId);
    }
}
