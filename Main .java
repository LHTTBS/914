public class Main {
    
abstract class Creature {
    abstract void eat();
}
interface Biter {
    void bit();
}
class Dog extends Creature implements Biter {
    
    public void eat() {
        System.out.println("I am a biter");
    }

    public void bit() {
        System.out.println("I like to eat bone");
    }
}

public class Main {
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.eat(); 
        dog.bit(); 
    }
}
}
