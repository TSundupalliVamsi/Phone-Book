public class PhoneBook {
    Contact[] contacts = new Contact[100];
    int count = 0;

    void addContact(String name, Type type, String phoneNumber) {
        if (count < contacts.length) {
            contacts[count] = new Contact(name, type, phoneNumber);
            count++;
            System.out.println("Contact added!");
        } else {
            System.out.println("Phone book is full!");
        }
    }

    void searchContact(String name) {
        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (contacts[i].name.equalsIgnoreCase(name)) {
                contacts[i].display();
                found = true;
                break;
            }
        }
        if (!found)
            System.out.println("Contact not found!");
    }

    void deleteContact(String name) {
        boolean deleted = false;
        for (int i = 0; i < count; i++) {
            if (contacts[i].name.equalsIgnoreCase(name)) {
                for (int j = i; j < count - 1; j++) {
                    contacts[j] = contacts[j + 1];
                }
                contacts[count - 1] = null;
                count--;
                deleted = true;
                System.out.println("Contact deleted!");
                break;
            }
        }
        if (!deleted)
            System.out.println("Contact not found!");
    }

    void displayAll() {
        if (count == 0) {
            System.out.println("No contacts available!");
            return;
        }

        System.out.println("----- ALL CONTACTS -----");
        for (int i = 0; i < count; i++) {
            contacts[i].display();
        }
    }
}
