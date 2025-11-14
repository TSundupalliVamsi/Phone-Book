import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PhoneBook phoneBook = new PhoneBook();
        int choice;

        do {
            System.out.println("===== PHONE BOOK MENU =====");
            System.out.println("1. Add Contact");
            System.out.println("2. Search Contact");
            System.out.println("3. Delete Contact");
            System.out.println("4. Display All Contacts");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter type (HOME/OFFICE): ");
                    String typeInput = sc.nextLine().toUpperCase();
                    Type type;

                    if (typeInput.equals("HOME")) {
                        type = Type.HOME;
                    } else if (typeInput.equals("OFFICE")) {
                        type = Type.OFFICE;
                    } else {
                        System.out.println("Invalid type! Defaulting to HOME.");
                        type = Type.HOME;
                    }

                    System.out.print("Enter phone number: ");
                    String phone = sc.nextLine();

                    phoneBook.addContact(name, type, phone);
                    break;

                case 2:
                    System.out.print("Enter name to search: ");
                    name = sc.nextLine();
                    phoneBook.searchContact(name);
                    break;

                case 3:
                    System.out.print("Enter name to delete: ");
                    name = sc.nextLine();
                    phoneBook.deleteContact(name);
                    break;

                case 4:
                    phoneBook.displayAll();
                    break;

                case 5:
                    System.out.println("Exiting... Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 5);

        sc.close();
    }
}
