import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

public class LinkedListDemo {


    public static void main(String[] args) {
        
       LinkedList<String> linkedlist=new LinkedList<String>();
       linkedlist.add("ganpati");
       linkedlist.add("krishna");
       linkedlist.add("shiva");
       linkedlist.add("narayan");
       linkedlist.add("indra");

       linkedlist.indexOf("krishna");
       linkedlist.lastIndexOf("ram");
       linkedlist.offer("vitthal");
       linkedlist.size();
       
       System.out.println(linkedlist);
       System.out.println(linkedlist.isEmpty());
       
    
       for(String value:linkedlist)
       {
        System.out.println(value);
       }

       Iterator<String> it=linkedlist.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }

        ListIterator<String>list=linkedlist.listIterator();
        while (list.hasNext()) {
            System.out.println(list.next());
        }

        Iterator<String> it1=linkedlist.iterator();
        it1.next();
        it1.next();
        it1.remove();

        ListIterator<String>list1=linkedlist.listIterator();

        list1.next();
        list1.add("pavandev");
        list1.next();
        list1.next();
        list1.remove();
        list1.next();
        list1.set("parvati");       

    }

    
}
