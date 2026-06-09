interface A
{
    void displayOfA();
}

interface B
{
    void displayOfB();
}

class C implements A, B
{
    public void displayOfA()
    {
        System.out.println("Display of Interface A");
    }

    public void displayOfB()
    {
        System.out.println("Display of Interface B");
    }
}

public class MultipleInheritance
{
    public static void main(String[] args)
    {
        C c = new C();

        c.displayOfA();
        c.displayOfB();
    }
}