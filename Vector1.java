import java.util.ArrayList;
import java.util.Vector;

public class Vector1 {
    
    public static void main(String[] args) {
        
        Vector<Integer> vc = new Vector<>();

        vc.add( 111);
        vc.add( 112);
        vc.add( 1183);
        vc.add( 114);

        System.out.println(vc);

        System.out.println(vc.get(1));
        vc.set(2, 113);
        System.out.println(vc);
        System.out.println(vc.contains(114));
        System.out.println(vc.isEmpty());
    }
}
