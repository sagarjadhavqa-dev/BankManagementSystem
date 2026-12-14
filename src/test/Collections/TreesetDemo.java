import java.util.Iterator;
import java.util.TreeSet;

public class TreesetDemo {
   
    public static void main(String[] args) {
        
        TreeSet<String> treeset=new TreeSet<>();
        treeset.add("kalyan");
        treeset.add("dombivili");
        treeset.add("thakurli");
        treeset.add("diva");
        treeset.add("mumbra");
        treeset.add("thane");
        treeset.add("bhandup");

        System.out.println(treeset);

        Iterator<String> it=treeset.iterator();

        while (it.hasNext()) {
            System.out.println(it.next());
        }

        Iterator<String> it1=treeset.descendingIterator();

        while (it1.hasNext()) {
            System.out.println(it1.next());
        }
    }
}
