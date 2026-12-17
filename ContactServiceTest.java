import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * ContactServiceTest.java
 * Unit tests for the ContactService class requirements.
 */
public class ContactServiceTest {

    private ContactService service;

    // Runs before each test so every test starts with a fresh service
    @BeforeEach
    public void setUp() {
        service = new ContactService();
    }

    // ---------- Adding contacts ----------

    @Test
    public void testAddContact() {
        Contact contact = new Contact("ID1", "Tiffany", "Thans", "4055551234", "123 Main St");
        service.addContact(contact);
        assertNotNull(service.getContact("ID1"));
    }

    @Test
    public void testAddDuplicateContactId() {
        service.addContact(new Contact("ID1", "Tiffany", "Thans", "4055551234", "123 Main St"));
        assertThrows(IllegalArgumentException.class, () ->
            service.addContact(new Contact("ID1", "Jane", "Doe", "4055559999", "456 Oak St")));
    }

    @Test
    public void testAddNullContact() {
        assertThrows(IllegalArgumentException.class, () -> service.addContact(null));
    }

    // ---------- Deleting contacts ----------

    @Test
    public void testDeleteContact() {
        service.addContact(new Contact("ID1", "Tiffany", "Thans", "4055551234", "123 Main St"));
        service.deleteContact("ID1");
        assertNull(service.getContact("ID1"));
    }

    @Test
    public void testDeleteContactNotFound() {
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact("NOPE"));
    }

    // ---------- Updating contacts ----------

    @Test
    public void testUpdateFirstName() {
        service.addContact(new Contact("ID1", "Tiffany", "Thans", "4055551234", "123 Main St"));
        service.updateFirstName("ID1", "Jane");
        assertEquals("Jane", service.getContact("ID1").getFirstName());
    }

    @Test
    public void testUpdateLastName() {
        service.addContact(new Contact("ID1", "Tiffany", "Thans", "4055551234", "123 Main St"));
        service.updateLastName("ID1", "Doe");
        assertEquals("Doe", service.getContact("ID1").getLastName());
    }

    @Test
    public void testUpdatePhone() {
        service.addContact(new Contact("ID1", "Tiffany", "Thans", "4055551234", "123 Main St"));
        service.updatePhone("ID1", "9185550000");
        assertEquals("9185550000", service.getContact("ID1").getPhone());
    }

    @Test
    public void testUpdateAddress() {
        service.addContact(new Contact("ID1", "Tiffany", "Thans", "4055551234", "123 Main St"));
        service.updateAddress("ID1", "456 Oak St");
        assertEquals("456 Oak St", service.getContact("ID1").getAddress());
    }

    @Test
    public void testUpdateContactNotFound() {
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("NOPE", "Jane"));
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("NOPE", "Doe"));
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("NOPE", "9185550000"));
        assertThrows(IllegalArgumentException.class, () -> service.updateAddress("NOPE", "456 Oak St"));
    }

    @Test
    public void testUpdateWithInvalidValue() {
        service.addContact(new Contact("ID1", "Tiffany", "Thans", "4055551234", "123 Main St"));
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("ID1", "123"));
        // The original value should stay the same after a failed update
        assertEquals("4055551234", service.getContact("ID1").getPhone());
    }
}