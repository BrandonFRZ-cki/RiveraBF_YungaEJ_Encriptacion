package ups;

public class Inicio {
    public static void main(String[] args) {
        testDesplazamiento();
    }

    public static void testDesplazamiento() {
        String mensaje = "HELLO";
        int desplazamiento = 3;

        IEncriptable<String> algoritmo = new EncriptadorDesplazamiento(desplazamiento);
        InvokerEncriptable<String> invoker = new InvokerEncriptable<>(algoritmo);

        String resultado = invoker.encriptar(mensaje);
        System.out.println(resultado);

    }
    public static void TestBit(){}
}
