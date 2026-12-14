import java.util.HashSet;
import java.util.Iterator;

public class HashSetDemo {
    


    public static void main(String[] args) {
        

        HashSet<String> hashset=new HashSet<String>();
        hashset.add("kareena");
        hashset.add("katrina");
        hashset.add("karishma");
        hashset.add("kiara");
        hashset.add("kim");
        hashset.add("kia");

        System.out.println(hashset);

        System.out.println(hashset.isEmpty());
        System.out.println(hashset.contains("kareena"));

        HashSet<String> otherhashset=new HashSet<>();
        otherhashset.add("karan");
        otherhashset.add("ranbir");

        hashset.addAll(otherhashset);
        System.out.println(hashset);


        Iterator<String> it=hashset.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }

        

    }
}
