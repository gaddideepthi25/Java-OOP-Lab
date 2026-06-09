abstract class Animal
{
    public abstract void animalsound();

    public void sleep()
    {
        System.out.println("Zzz");
    }
}

class Cat extends Animal
{
    public void animalsound()
    {
        System.out.println("meow....meow");
    }
}

public class AbstractClass
{
    public static void main(String[] args)
    {
        Cat mycat = new Cat();
        mycat.animalsound();
        mycat.sleep();
    }
}