import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

/**
 * ContactTest.java
 * Unit tests for the Contact class requirements.
 */
public class ContactTest {

    // ---------- Creating a valid contact ----------

    @Test
    public void testValidContact() {
        Contact contact = new Contact("1234567890", "Tiffany", "Thans", "4055551234", "123 Main St, Stillwater OK");
        assertEquals("1234567890", contact.getContactId());
        assertEquals("Tiffany", contact.getFirstName());
        assertEquals("Thans", contact.getLastName());
        assertEquals("4055551234", contact.getPhone());
        assertEquals("123 Main St, Stillwater OK", contact.getAddress());
    }

    // ---------- Contact ID ----------

    @Test
    public void testContactIdNull() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact(null, "Tiffany", "Thans", "4055551234", "123 Main St"));
    }

    @Test
    public void testContactIdTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345678901", "Tiffany", "Thans", "4055551234", "123 Main St"));
    }

    @Test
    public void testContactIdNotUpdatable() {
        // There is no setter for the contact ID, so updating other fields must not change it
        Contact contact = new Contact("ID1", "Tiffany", "Thans", "4055551234", "123 Main St");
        contact.setFirstName("Jane");
        assertEquals("ID1", contact.getContactId());
    }

    // ---------- First name ----------

    @Test
    public void testFirstNameNull() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("ID1", null, "Thans", "4055551234", "123 Main St"));
    }

    @Test
    public void testFirstNameTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("ID1", "Christopher", "Thans", "4055551234", "123 Main St"));
    }

    @Test
    public void testFirstNameExactlyTenCharacters() {
        Contact contact = new Contact("ID1", "Alexandria", "Thans", "4055551234", "123 Main St");
        assertEquals("Alexandria", contact.getFirstName());
    }

    @Test
    public void testSetFirstNameInvalid() {
        Contact contact = new Contact("ID1", "Tiffany", "Thans", "4055551234", "123 Main St");
        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName("Christopher"));
    }

    // ---------- Last name ----------

    @Test
    public void testLastNameNull() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("ID1", "Tiffany", null, "4055551234", "123 Main St"));
    }

    @Test
    public void testLastNameTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("ID1", "Tiffany", "Montgomerys", "4055551234", "123 Main St"));
    }

    @Test
    public void testSetLastNameInvalid() {
        Contact contact = new Contact("ID1", "Tiffany", "Thans", "4055551234", "123 Main St");
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName("Montgomerys"));
    }

    // ---------- Phone ----------

    @Test
    public void testPhoneNull() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("ID1", "Tiffany", "Thans", null, "123 Main St"));
    }

    @Test
    public void testPhoneTooShort() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("ID1", "Tiffany", "Thans", "405555123", "123 Main St"));
    }

    @Test
    public void testPhoneTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("ID1", "Tiffany", "Thans", "40555512345", "123 Main St"));
    }

    @Test
    public void testPhoneNotDigits() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("ID1", "Tiffany", "Thans", "405555123a", "123 Main St"));
    }

    @Test
    public void testSetPhoneInvalid() {
        Contact contact = new Contact("ID1", "Tiffany", "Thans", "4055551234", "123 Main St");
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("12345"));
    }

    // ---------- Address ----------

    @Test
    public void testAddressNull() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("ID1", "Tiffany", "Thans", "4055551234", null));
    }

    @Test
    public void testAddressTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("ID1", "Tiffany", "Thans", "4055551234", "1234567890123456789012345678901"));
    }

    @Test
    public void testAddressExactlyThirtyCharacters() {
        Contact contact = new Contact("ID1", "Tiffany", "Thans", "4055551234", "123456789012345678901234567890");
        assertEquals("123456789012345678901234567890", contact.getAddress());
    }

    @Test
    public void testSetAddressInvalid() {
        Contact contact = new Contact("ID1", "Tiffany", "Thans", "4055551234", "123 Main St");
        assertThrows(IllegalArgumentException.class, () -> contact.setAddress(null));
        assertThrows(IllegalArgumentException.class, () ->
            contact.setAddress("1234567890123456789012345678901"));
    }
}