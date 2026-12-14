import java.util.Enumeration;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Vector;

public class VectorListDemo {

    public static void main(String[] args) {
        
      Vector<String> vectorlist=new Vector<String>();
      vectorlist.add("sagar");
      vectorlist.add("sayali");
      vectorlist.add("saniya");
      vectorlist.add("shubham");
      vectorlist.add("sarthak");
      vectorlist.add("sanika");

      System.out.println(vectorlist);

      vectorlist.elementAt(2);
      System.out.println(vectorlist.firstElement());
      System.out.println(vectorlist.lastElement());
      System.out.println(vectorlist.size());
      System.out.println(vectorlist.isEmpty());
      vectorlist.remove(4);
      System.out.println(vectorlist.clone());
      System.out.println(vectorlist.contains("sagar"));

      Vector<String> othervectorlist=new Vector<String>();
      othervectorlist.add("akash");
      othervectorlist.add("arambh");

      vectorlist.addAll(othervectorlist);
      System.out.println(vectorlist);



      for(String value:vectorlist)
      {
        System.out.println(value);
      }

      Iterator<String> it=vectorlist.iterator();

      while(it.hasNext())
      {
        System.out.println(it.next());
      }
          //forward traverse
      ListIterator<String> list=vectorlist.listIterator();

      while(list.hasNext())
      {
        System.out.println(list.next());

      }

      //backward traverse
      ListIterator<String> list2=vectorlist.listIterator(vectorlist.size());

      while(list2.hasPrevious())
      {
        System.out.println(list2.previous());

      }

      Enumeration<String> enu=vectorlist.elements();

      while (enu.hasMoreElements()) {
        System.out.println(enu.nextElement());
      }

      Iterator<String> it1=vectorlist.iterator();
      it1.next();
      it1.next();
      it1.remove();
      
      ListIterator<String> list1=vectorlist.listIterator();
      list1.next();
      list1.next();
      list1.remove();
      list1.next();
      list1.add("sachin");
      list1.next();
      list1.set("saurav");
      list1.previous();


      Enumeration<String> enu1=vectorlist.elements();
      enu1.nextElement();
      enu1.nextElement();
















    }
}
