package ups;

import java.util.Arrays;
import java.util.List;

public class Inicio {
    public static void main(String[] args) {
        testBit();
    }

    public static void TestDesplazamiento() {}
    public static void testBit(){
        List<Character> mensaje = Arrays.asList('H','E','L','L','O');
        String llave = "KEY";

        InvokerEncriptable<List<Character>> invoker = new InvokerEncriptable<>(new EncriptadorBit(llave));

        invoker.encriptar(mensaje);
    }
}
