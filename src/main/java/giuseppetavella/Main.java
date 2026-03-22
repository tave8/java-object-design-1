package giuseppetavella;

import giuseppetavella.objects.*;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        
        // EXAMPLE: ? super I1
        List<? super I1> list1 = new ArrayList<>();
        
        list1.add(new C3());
        list1.add(new C4());
        
        // EXAMPLE: ? super I2
        List<? super I2> list2 = new ArrayList<>();
        
        list2.add(new C4());
        
        // EXAMPLE: ? super C2
        List<? super C2> list3 = new ArrayList<>();
        
        list3.add(new C2());
        list3.add(new C5());
     
        // EXAMPLE
        method1(new C2());
        method1(new C5());
        
        // EXAMPLE
        method2(new C3());
        method2(new C4());
        
        // EXAMPLE
        method3(new C5());
        method3(new C6());
        method3(new C3());
        method3(new C4());
        
        // EXAMPLE
        method4(new C8());
        method4(new C3());
        method4(new C4());
    }
    
    private static <T extends C2> void method1(T x) {
        System.out.println(x);
    }
    
    private static <T extends I1> void method2(T x) {
        System.out.println(x);
    }
    
    private static <T extends I3> void method3(T x) {
        System.out.println(x);
    }
    
    private static <T extends I1 & I3> void method4(T x) {
        System.out.println(x);
    }
    
}
