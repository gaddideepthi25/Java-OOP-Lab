interface A
{
	void method1();
	void method2();
}
interface B extends A
{
	void method3();
}
class Testdemo implements B
{
	public void method1()
	{
		System.out.println("method 1");
	}
	public void method2()
	{
		System.out.println("method 2");
	}
	public void method3()
	{
		System.out.println("method 3");
	}
	public void method4()
	{
		System.out.println("method 4");
	}
	public static void main(String[] args)
	{
		A a=new Testdemo();
		a.method1();
		a.method2();

		B b=new Testdemo();
		b.method3();

		Testdemo t=new Testdemo();
		t.method4();
	}
}