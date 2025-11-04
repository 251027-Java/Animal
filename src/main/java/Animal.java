public abstract class Animal {
    // Fields
    private String name;


    // Constructors
    public Animal() {

    }

    public Animal(String name) {
        this.name = name;
    }

    // Methods
    public void eat() {
        System.out.println("Om nomnom!");
    }
    public abstract void makeSound();
}
