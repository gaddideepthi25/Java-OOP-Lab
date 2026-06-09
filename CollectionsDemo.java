import java.util.ArrayList;

public class CollectionsDemo
{
    public static void main(String[] args)
    {
        ArrayList<String> list = new ArrayList<>();

        list.add("Apple");
        list.add("Banana");

        for(String s : list)
        {
            System.out.println(s);
        }
    }
}