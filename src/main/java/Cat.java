public class Cat extends Animal implements IMammal{
    // Fields

    // Constructor

    //Methods
    @Override
    public void makeSound() {
        System.out.println("Meow!");
    }

    @Override
    public void giveBirth() {
        System.out.println("Gives birth to kittens!");
    }
}
