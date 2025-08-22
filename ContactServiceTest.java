import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ContactServiceTest {
    private ContactService service;
    private Contact contact1;
    private Contact contact2;

    @BeforeEach // Set up the test environment
    public void setUp() {
        service = new ContactService();   // Create a new ContactService
        contact1 = new Contact("1", "Alice", "Smith", "1111111111", "1 road St");
        contact2 = new Contact("2", "Bob", "Jones", "2222222222", "2 street Ave");
    }

    @Test // Test adding a contact with a unique ID
    public void testAddContactUniqueId() {
        assertAll("Adding contacts with unique IDs",
            () -> assertTrue(service.addContact(contact1)),
            () -> assertTrue(service.addContact(contact2))
        );
    }

    @Test // Test adding a contact with a duplicate ID
    public void testAddContactDuplicateId() {
        assertAll("Adding contacts with duplicate IDs",
            () -> assertTrue(service.addContact(contact1)),
            () -> {
                Contact duplicate = new Contact("1", "Charlie", "Brown", "3333333333", "3 Cherry Ave");
                assertFalse(service.addContact(duplicate));
            }
        );
    }

    @Test // Test deleting a contact
    public void testDeleteContact() {
        service.addContact(contact1); 
        assertAll("Deleting contacts",
            () -> assertTrue(service.deleteContact("1")),
            () -> assertFalse(service.deleteContact("1")), // Already deleted
            () -> assertFalse(service.deleteContact("999")) // Non-existent
        );
    }

    @Test // Test updating the first name of a contact
    public void testUpdateFirstName() {
        service.addContact(contact1);
        assertAll("Updating first names",
            () -> assertTrue(service.updateFirstName("1", "Eve")),
            () -> assertFalse(service.updateFirstName("999", "Eve")), // Non-existent
            () -> assertFalse(service.updateFirstName("1", null)), // Invalid
            () -> assertFalse(service.updateFirstName("1", "TestingToolongName")) // Invalid
        );
    }

    @Test // Test updating the last name of a contact
    public void testUpdateLastName() {
        service.addContact(contact1);
        assertAll("Updating last names",
            () -> assertTrue(service.updateLastName("1", "White")),
            () -> assertFalse(service.updateLastName("999", "White")), // Non-existent
            () -> assertFalse(service.updateLastName("1", null)), // Invalid
            () -> assertFalse(service.updateLastName("1", "TestingToolongName")) // Invalid
        );
    }

    @Test // Test updating the phone number of a contact
    public void testUpdatePhoneNumber() {
        service.addContact(contact1);
        assertAll("Updating phone numbers",
            () -> assertTrue(service.updatePhoneNumber("1", "1234567890")),
            () -> assertFalse(service.updatePhoneNumber("999", "1234567890")), // Non-existent
            () -> assertFalse(service.updatePhoneNumber("1", null)), // Invalid
            () -> assertFalse(service.updatePhoneNumber("1", "123")), // Invalid
            () -> assertFalse(service.updatePhoneNumber("1", "12345678901")) // Invalid
        );
    }

    @Test // Test updating the address of a contact 
    public void testUpdateAddress() {
        service.addContact(contact1); //
        assertAll("Updating addresses",
            () -> assertTrue(service.updateAddress("1", "New Address")),
            () -> assertFalse(service.updateAddress("999", "New Address")), // Non-existent
            () -> assertFalse(service.updateAddress("1", null)), // Invalid
            () -> assertFalse(service.updateAddress("1", "This address is long to be valid for the field")) // Invalid
        );
    }
}
