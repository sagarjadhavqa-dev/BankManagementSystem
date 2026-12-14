import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.ArrayList;

public class ArrayListDemo {

  public static void main(String[] args) {
    
    List<String> arraylist=new ArrayList<String>();

    arraylist.add("Sagar");
    arraylist.add("Sayali");
    arraylist.add("shreya");
    arraylist.add("aishwarya");
    arraylist.add("karan");
    arraylist.add("Sagar"); //duplicate element
    arraylist.add(null);

    System.out.println(arraylist);

    System.out.println(arraylist.getFirst());
    System.out.println(arraylist.getLast());
    arraylist.set(4,"kalina");
    System.out.println(arraylist.isEmpty());

    System.out.println(arraylist.indexOf("aishwarya"));
    System.out.println(arraylist.lastIndexOf("Sagar"));

    System.out.println(arraylist.size());

    //Iterating through the list
    //1)For Each Loop

    for(String value:arraylist)
    {
       System.out.println(value);
    }

    //2)Iterator

    Iterator<String> it=arraylist.iterator();
    it.next();
    it.next();
    it.remove();

    while (it.hasNext()) {
        
        System.out.println(it.next());
    }

    //3)List Iterator

    ListIterator<String> li=arraylist.listIterator();

    while (li.hasNext()) {
        System.out.println(li.next());
    }











  }  

  




}