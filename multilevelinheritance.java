class A
{
	public void displayOfA()
	{
		System.out.println("Display of class A");
	}
}
class B extends A
{
	public void displayOfB()
	{
		System.out.println("Display of class B");
	}
}
class C extends B
{
	public void displayOfC()
	{
		System.out.println("Display of class C");
	}
}
class multilevelinheritance
{
	public static void main(String[] args)
	{
		C c=new C();
		c.displayOfA();
		c.displayOfB();
		c.displayOfC();
	}
}
