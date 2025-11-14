import java.util.Comparator;
import java.util.Map;
import java.util.function.Predicate;

public class Contact {
    String name;
    Type type;
    String phoneNumber;

    Contact(String name, Type type, String phoneNumber) {
        this.name = name;
        this.type = type;
        this.phoneNumber = phoneNumber;
    }
    void display() {
        System.out.println(name + ": " + phoneNumber + ", " + type);
    }
}
