import java.util.HashMap;
import java.util.Map;

public class ContactService {
    // Attributes
    private Map<String, Contact> contacts = new HashMap<>(); // HashMap to store the contacts

    // Add a new contact
    public boolean addContact(Contact contact) {
        if (contacts.containsKey(contact.getContactId())) { // If the contact already exists, return false
            return false;
        }
        contacts.put(contact.getContactId(), contact); // Add the contact to the HashMap
        return true;
    }

    // Delete a contact by ID
    public boolean deleteContact(String contactId) {
        if (!contacts.containsKey(contactId)) { // If the contact does not exist, return false
            return false;
        }
        contacts.remove(contactId); // Remove the contact from the HashMap
        return true;
    }

    // Update first name by contact ID
    public boolean updateFirstName(String contactId, String newFirstName) {
        Contact contact = contacts.get(contactId); // Get the contact from the HashMap
        if (contact == null) { // If the contact does not exist, return false
            return false;
        }
        try { // Create a new contact with the updated first name
            Contact updated = new Contact(contact.getContactId(), newFirstName, contact.getLastName(), contact.getPhoneNumber(), contact.getAddress());
            contacts.put(contactId, updated); // Update the contact in the HashMap
            return true;
        } catch (IllegalArgumentException e) { // If the new first name is invalid, return false
            return false;
        }
    }

    // Update last name by contact ID
    public boolean updateLastName(String contactId, String newLastName) {
        Contact contact = contacts.get(contactId); // Get the contact from the HashMap
        if (contact == null) { // If the contact does not exist, return false
            return false;
        }
        try {
            Contact updated = new Contact(contact.getContactId(), contact.getFirstName(), newLastName, contact.getPhoneNumber(), contact.getAddress());
            contacts.put(contactId, updated); // Update the contact in the HashMap
            return true;
        } catch (IllegalArgumentException e) { // If the new last name is invalid, return false
            return false;
        }
    }

    // Update phone number by contact ID
    public boolean updatePhoneNumber(String contactId, String newPhoneNumber) {
        Contact contact = contacts.get(contactId); // Get the contact from the HashMap
        if (contact == null) { // If the contact does not exist, return false
            return false;
        }
        try {
            Contact updated = new Contact(contact.getContactId(), contact.getFirstName(), contact.getLastName(), newPhoneNumber, contact.getAddress());
            contacts.put(contactId, updated); // Update the contact in the HashMap
            return true;
        } catch (IllegalArgumentException e) { // If the new phone number is invalid, return false
            return false;
        }
    }

    // Update address by contact ID
    public boolean updateAddress(String contactId, String newAddress) {
        Contact contact = contacts.get(contactId); // Get the contact from the HashMap
        if (contact == null) { // If the contact does not exist, return false
            return false;
        }
        try {
            Contact updated = new Contact(contact.getContactId(), contact.getFirstName(), contact.getLastName(), contact.getPhoneNumber(), newAddress);
            contacts.put(contactId, updated); // Update the contact in the HashMap
            return true;
        } catch (IllegalArgumentException e) { // If the new address is invalid, return false
            return false;
        }
    }


}
