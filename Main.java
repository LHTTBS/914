import java.util.Scanner;

// 抽象类 Creature
abstract class Creature {
    abstract void eat();
    abstract void makeSound(); // 增加抽象方法 makeSound()
}

// 接口 Biter
interface Biter {
    void bit();
}

// 接口 Swimmer
interface Swimmer {
    void swim();
}

// 接口 Flyer
interface Flyer {
    void fly();
}

// Dog 类继承 Creature 类并实现 Biter 接口
class Dog extends Creature implements Biter {
    private String name;

    public Dog(String name) {
        this.name = name;
    }

    @Override
    public void eat() {
        System.out.println(name + " likes to eat bone");
    }

    @Override
    public void makeSound() {
        System.out.println(name + " says: Woof woof!");
    }

    @Override
    public void bit() {
        System.out.println(name + " can bite");
    }
}

// Cat 类继承 Creature 类并实现 Biter 接口
class Cat extends Creature implements Biter {
    private String name;

    public Cat(String name) {
        this.name = name;
    }

    @Override
    public void eat() {
        System.out.println(name + " likes to eat fish");
    }

    @Override
    public void makeSound() {
        System.out.println(name + " says: Meow meow!");
    }

    @Override
    public void bit() {
        System.out.println(name + " can scratch");
    }
}

// Fish 类继承 Creature 类并实现 Swimmer 接口
class Fish extends Creature implements Swimmer {
    private String name;

    public Fish(String name) {
        this.name = name;
    }

    @Override
    public void eat() {
        System.out.println(name + " likes to eat plankton");
    }

    @Override
    public void makeSound() {
        System.out.println(name + " says: Blub blub!");
    }

    @Override
    public void swim() {
        System.out.println(name + " can swim");
    }
}

// Bird 类继承 Creature 类并实现 Flyer 接口
class Bird extends Creature implements Flyer {
    private String name;

    public Bird(String name) {
        this.name = name;
    }

    @Override
    public void eat() {
        System.out.println(name + " likes to eat worms");
    }

    @Override
    public void makeSound() {
        System.out.println(name + " says: Chirp chirp!");
    }

    @Override
    public void fly() {
        System.out.println(name + " can fly");
    }
}

// Main 类
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the pet type (Dog, Cat, Fish, Bird): ");
        String petType = scanner.nextLine();

        System.out.println("Enter the pet name: ");
        String petName = scanner.nextLine();

        Creature pet = null;

        switch (petType.toLowerCase()) {
            case "dog":
                pet = new Dog(petName);
                ((Dog) pet).bit();
                break;
            case "cat":
                pet = new Cat(petName);
                ((Cat) pet).bit();
                break;
            case "fish":
                pet = new Fish(petName);
                ((Fish) pet).swim();
                break;
            case "bird":
                pet = new Bird(petName);
                ((Bird) pet).fly();
                break;
            default:
                System.out.println("Unsupported pet type.");
                return;
        }

        pet.eat();
        pet.makeSound();
    }
}