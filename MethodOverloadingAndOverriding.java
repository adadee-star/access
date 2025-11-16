// Demonstration of Method Overloading and Method Overriding

// Base class
class Animal {
    // Method that will be overridden
    public void makeSound() {
        System.out.println("Animal makes a generic sound");
    }

    public void move() {
        System.out.println("Animal is moving");
    }
}

// Dog class that overrides Animal methods and uses overloading
class Dog extends Animal {
    // METHOD OVERRIDING: Replacing parent class method with same signature
    @Override
    public void makeSound() {
        System.out.println("Dog barks: Woof! Woof!");
    }

    // METHOD OVERLOADING: Same method name, different parameters
    // This is overloading - multiple methods with same name but different
    // parameters
    public void makeSound(int times) {
        for (int i = 0; i < times; i++) {
            System.out.println("Dog barks: Woof!");
        }
    }

    // METHOD OVERLOADING: Different parameter types
    public void makeSound(String sound) {
        System.out.println("Dog makes sound: " + sound);
    }

    // METHOD OVERLOADING: Multiple parameters
    public void makeSound(String sound, int times) {
        for (int i = 0; i < times; i++) {
            System.out.println("Dog makes sound: " + sound);
        }
    }

    // METHOD OVERRIDING: Replacing parent class method
    @Override
    public void move() {
        System.out.println("Dog runs on four legs");
    }

    // Additional method specific to Dog class
    public void fetch() {
        System.out.println("Dog fetches the ball");
    }
}

// Cat class that also demonstrates overriding and overloading
class Cat extends Animal {
    // METHOD OVERRIDING: Replacing parent class method
    @Override
    public void makeSound() {
        System.out.println("Cat meows: Meow! Meow!");
    }

    // METHOD OVERLOADING: Same method name, different parameters
    public void makeSound(int times) {
        for (int i = 0; i < times; i++) {
            System.out.println("Cat meows: Meow!");
        }
    }

    // METHOD OVERLOADING: Different parameter type
    public void makeSound(String sound) {
        System.out.println("Cat makes sound: " + sound);
    }

    // METHOD OVERRIDING: Replacing parent class method
    @Override
    public void move() {
        System.out.println("Cat walks silently on four legs");
    }
}

// Main class to demonstrate the concepts
public class MethodOverloadingAndOverriding {
    public static void main(String[] args) {
        System.out.println("=== DEMONSTRATING METHOD OVERRIDING ===\n");

        // Create instances
        Animal myAnimal = new Animal();
        Dog myDog = new Dog();
        Cat myCat = new Cat();

        // Demonstrate overriding - same method name, different implementations
        System.out.println("Calling makeSound() on each object:");
        myAnimal.makeSound(); // Calls Animal's makeSound
        myDog.makeSound(); // Calls Dog's overridden makeSound
        myCat.makeSound(); // Calls Cat's overridden makeSound

        System.out.println("\nCalling move() on each object:");
        myAnimal.move(); // Calls Animal's move
        myDog.move(); // Calls Dog's overridden move
        myCat.move(); // Calls Cat's overridden move

        System.out.println("\n=== DEMONSTRATING METHOD OVERLOADING ===\n");

        // Demonstrate overloading - same method name, different signatures
        System.out.println("Method Overloading in Dog class:");
        myDog.makeSound(); // Calls makeSound() - no parameters
        myDog.makeSound(3); // Calls makeSound(int) - overloaded
        myDog.makeSound("Arf!"); // Calls makeSound(String) - overloaded
        myDog.makeSound("Bark", 2); // Calls makeSound(String, int) - overloaded

        System.out.println("\nMethod Overloading in Cat class:");
        myCat.makeSound(); // Calls makeSound() - no parameters
        myCat.makeSound(2); // Calls makeSound(int) - overloaded
        myCat.makeSound("Hiss!"); // Calls makeSound(String) - overloaded

        System.out.println("\n=== POLYMORPHISM IN ACTION ===\n");

        // Demonstrate polymorphism with overriding
        Animal[] animals = { myAnimal, myDog, myCat };
        System.out.println("Using polymorphism to call overridden methods:");
        for (Animal animal : animals) {
            animal.makeSound();
            animal.move();
            System.out.println();
        }

        System.out.println("\nDog-specific methods:");
        myDog.fetch();
    }
}

/*
 * SUMMARY:
 * 
 * METHOD OVERLOADING:
 * - Same method name with different parameter lists
 * - Can have different number of parameters
 * - Can have different parameter types
 * - Can have different order of parameter types
 * - Happens in the SAME class (or with inheritance)
 * - Decided at COMPILE TIME (static binding)
 * - Improves code readability
 * 
 * Examples in Dog class:
 * - makeSound()
 * - makeSound(int times)
 * - makeSound(String sound)
 * - makeSound(String sound, int times)
 * 
 * METHOD OVERRIDING:
 * - Replacing a method from parent class in child class
 * - Must have the same method signature (name and parameters)
 * - Must have the same or covariant return type
 * - Cannot have more restrictive access modifier
 * - Happens in INHERITANCE hierarchy
 * - Decided at RUNTIME (dynamic binding)
 * - Enables polymorphism
 * 
 * Examples:
 * - Dog and Cat override makeSound() and move() from Animal
 * - Each has its own implementation
 * 
 * POLYMORPHISM:
 * - Ability to use parent class reference to point to child class objects
 * - Allows dynamic method dispatch
 * - The correct method is called based on the actual object type, not reference
 * type
 */
