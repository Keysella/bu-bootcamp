import java.util.*;

public class ContactManager {

    public static void main(String[] args) {

        HashMap<String, Contact> contacts = new HashMap<>();

        // Step 4: add contacts here
        contacts.put("Ada Lovelace", new Contact("Ada Lovelace", "+1 617 555 0101"));
        contacts.put("Linus Torvalds", new Contact("Linus Torvalds", "+1 617 555 0102"));
        contacts.put("Grace Hopper", new Contact("Grace Hopper", "+1 617 555 0103"));
        contacts.put("Alan Turing", new Contact("Alan Turing", "+1 617 555 0104"));
        contacts.put("Margaret Hamilton", new Contact("Margaret Hamilton", "+1 617 555 0105"));
        System.out.println("Contacts added: " + contacts.size());

        // Step 5: look up a contact
        System.out.println();
        System.out.println("=== Lookup ===");
        lookupContact(contacts, "Ada Lovelace");
        lookupContact(contacts, "John Smith");

        // Step 6: print sorted list
        System.out.println();
        printSorted(contacts);

        removeContact(contacts, "Alan Turing");
        System.out.println();
        printSorted(contacts);
    }

    public static void lookupContact(HashMap<String, Contact> contacts, String name) {
        System.out.println("Looking up: " + name);
        Contact contact = contacts.get(name);
        if (contact == null) {
            System.out.println("Contact not found.");
        } else {
            System.out.println("Found: " + contact);
        }
    }

    public static void printSorted(HashMap<String, Contact> contacts) {
        ArrayList<Contact> sorted = new ArrayList<>(contacts.values());
        sorted.sort((a, b) -> a.getName().compareTo(b.getName()));
        System.out.println("=== All Contacts ===");
        int i;
        for (i = 0; i < sorted.size(); i++) {
            System.out.println(sorted.get(i));
        }
    }

    public static void removeContact(HashMap<String, Contact> contacts, String name) {
        if (contacts.remove(name) == null) {
            System.out.println("Could not remove " + name + ": contact not found.");
        } else {
            System.out.println("Removed: " + name);
        }
    }
}
