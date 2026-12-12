
class Dog {
    String name;
    int age;

    Dog(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    void bark() {
        System.out.println(name + ": Bowowowuuu!");
    }
}

public class App {
    public static void main(String[] args) {

        Dog goose = new Dog("Goose", 4);
        Dog rudy = new Dog("Rudy", 6);

        goose.displayInfo();
        goose.bark();

        System.out.println();

        rudy.displayInfo();
        rudy.bark();
    }
}
