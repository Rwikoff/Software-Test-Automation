package contact_service;

/**
 * The Contact class represents a single contact in the system.
 * It enforces business rules for ID, names, phone numbers, and addresses
 * through defensive programming in the constructor and mutator methods.
 */
public class Contact {
	private final String contactId; // Immutable after construction
	private String firstName;
	private String lastName;
	private String phone;
	private String address;
	
	/**
     * Constructs a new Contact with comprehensive validation.
     * * @param contactId Unique identifier (max 10 chars, non-null, non-updatable).
     * @param firstName Contact's first name (max 10 chars, non-null).
     * @param lastName  Contact's last name (max 10 chars, non-null).
     * @param phone     Contact's phone number (must be exactly 10 digits, non-null).
     * @param address   Contact's physical address (max 30 chars, non-null).
     * @throws IllegalArgumentException if any validation constraints are violated.
     */
	public Contact(String contactId, String firstName, String lastName, String phone, String address) {
		//validate contactId 
		if (contactId == null || contactId.length() > 10) {
			throw new IllegalArgumentException("Invalid Contact ID");
		}
		
		//validate firstName 
		if (firstName == null || firstName.length() > 10) {
			throw new IllegalArgumentException("Invalid First Name");
		}
		
		//validate lastName 
		if (lastName == null || lastName.length() > 10) {
			throw new IllegalArgumentException("Invalid Last Name");
		}
		
		//validate phone 
		if (phone == null || phone.length() != 10) {
			throw new IllegalArgumentException("Invalid Phone");
		}
		
		//validate address 
		if (address == null || address.length() > 30) {
			throw new IllegalArgumentException("Invalid Address");
		}
		
		this.contactId = contactId;
		this.firstName = firstName;
		this.lastName = lastName;
		this.phone = phone;
		this.address = address;
	}
	
	// --- Getters ---
	public String getContactId() { 
		return contactId; 
	}
	
	public String getFirstName() {
		return firstName;
	}
	
	public String getLastName() {
		return lastName;
	}
	
	public String getPhone() {
		return phone;
	}
	
	public String getAddress() {
		return address;
	}
	
	// --- Setters with Validation ---

	/**
     * Updates the first name.
     * @param firstName Valid first name (max 10 chars, non-null).
     */
	public void setFirstName(String firstName) {
		if (firstName == null || firstName.length() > 10) {
			throw new IllegalArgumentException("Invalid First Name");
		}
		
		this.firstName = firstName;
	}
	
	/**
     * Updates the last name.
     * @param lastName Valid last name (max 10 chars, non-null).
     */
	public void setLastName(String lastName) {
		if (lastName == null || lastName.length() > 10) {
			throw new IllegalArgumentException("Invalid Last Name");
		}
		
		this.lastName = lastName;
	}
	
	/**
     * Updates the phone number.
     * @param phone Valid phone number (exactly 10 digits, non-null).
     */
	public void setPhone(String phone) {
		if (phone == null || phone.length() != 10) {
			throw new IllegalArgumentException("Invalid Phone");
		}
		
		this.phone = phone;
	}
	
	/**
     * Updates the address.
     * @param address Valid address (max 30 characters, non-null).
     */
	public void setAddress(String address) {
		if (address == null || address.length() > 30) {
			throw new IllegalArgumentException("Invalid Address");
		}
		
		this.address = address;
	}
}
