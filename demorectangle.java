class Rectangle
{
	int length;
	int breadth;
	Rectangle(int length,int breadth)
	{
		this.length=length;
		this.breadth=breadth;
	}
	public void getArea()
	{
		int area=length*breadth;
		System.out.println("rectangle area:"+area);
	}
}
class demorectangle
{
	public static void main(String[] args)
	{
		Rectangle rec=new Rectangle(3,4);
		rec.getArea();
	}
}