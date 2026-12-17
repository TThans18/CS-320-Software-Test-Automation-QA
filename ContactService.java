import java.util.HashMap;
import java.util.Map;

/**
 * ContactService.java
 * Stores contacts in memory and allows them to be added, deleted, and updated by contact ID.
 */
public class ContactService {

    // In-memory storage, with the contact ID as the key so each ID stays unique
    private final Map<String, Contact> contacts = new HashMap<>();

    // Adds a contact; the contact ID must be unique
    public void addContact(Contact contact) {
        if (contact == null) {
            throw new IllegalArgumentException("Contact cannot be null");
        }
        if (contacts.containsKey(contact.getContactId())) {
            throw new IllegalArgumentException("Contact ID already exists");
        }
        contacts.put(contact.getContactId(), contact);
    }

    // Deletes a contact by contact ID
    public void deleteContact(String contactId) {
        if (contactId == null || !contacts.containsKey(contactId)) {
            throw new IllegalArgumentException("Contact ID not found");
        }
        contacts.remove(contactId);
    }

    // Updates the first name for the given contact ID
    public void updateFirstName(String contactId, String firstName) {
        getExistingContact(contactId).setFirstName(firstName);
    }

    // Updates the last name for the given contact ID
    public void updateLastName(String contactId, String lastName) {
        getExistingContact(contactId).setLastName(lastName);
    }

    // Updates the phone number for the given contact ID
    public void updatePhone(String contactId, String phone) {
        getExistingContact(contactId).setPhone(phone);
    }

    // Updates the address for the given contact ID
    public void updateAddress(String contactId, String address) {
        getExistingContact(contactId).setAddress(address);
    }

    // Returns the contact with the given ID, or null if it does not exist
    public Contact getContact(String contactId) {
        return contacts.get(contactId);
    }

    // Helper that finds a contact or throws an exception if the ID is not found
    private Contact getExistingContact(String contactId) {
        Contact contact = contacts.get(contactId);
        if (contact == null) {
            throw new IllegalArgumentException("Contact ID not found");
        }
        return contact;
    }
}