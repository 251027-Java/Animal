public class Bird extends Animal{
    // Fields

    // Methods
    public void layEgg() {
        System.out.println("It's an Egg!");
    }

    @Override
    public void makeSound() {
        System.out.println("Tweet Tweet!");
    }
}
