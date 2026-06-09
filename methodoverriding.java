class parent
{
	void show()
	{
		System.out.println("parent's show");
	}
}
class child extends parent
{
	void show()
	{
		System.out.println("child's show");
	}
}

class methodoverriding
{
	public static void main(String[] args)
	{
		parent obj1=new parent();
	    obj1.show();
	    parent obj2=new child();
	    obj2.show();
	}
}