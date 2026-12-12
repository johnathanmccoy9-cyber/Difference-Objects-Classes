
// The Dog class defines the attributes and behaviors
// that all Dog objects will have.
class Dog {
    String name;
    int age;

    // Constructor initializes each object's attributes.
    Dog(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Method that displays an object's individual information.
    void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    // Behavior shared by all Dog objects.
    void bark() {
        System.out.println(name + ": Bowowowuuu!");
    }
}

public class App {
    public static void main(String[] args) {

        // Goose and Rudy are two separate instances
        // of the same Dog class.
        Dog goose = new Dog("Goose", 4);
        Dog rudy = new Dog("Rudy", 6);

        // Each object has its own attribute values
        // but can use the same methods.
        goose.displayInfo();
        goose.bark();

        System.out.println();

        rudy.displayInfo();
        rudy.bark();
    }
}
