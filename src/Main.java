import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Set  set = new HashSet<>();

        Producto p1 = new Producto("A1234", "Pan");
        Producto p2 = new Producto("B1234", "Leche");
        Producto p3 = new Producto("C1234", "Manteca");
        Producto p4 = new Producto("C1234", "Manteca");


        set.add(p1);
        set.add(p2);
        set.add(p3);
        set.add(p4);

        System.out.println(set);
    }
}