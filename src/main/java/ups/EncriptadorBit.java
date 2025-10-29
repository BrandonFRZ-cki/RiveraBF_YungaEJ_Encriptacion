package ups;

import java.util.ArrayList;
import java.util.List;

public class EncriptadorBit implements IEncriptable<List<Character>>{

    private String llave;

    public EncriptadorBit(String llave) {
        this.llave = llave;
    }

    @Override
    public List<Character> encriptar(List<Character> mensaje) {
        System.out.println("ALGORITMO POT BIT");
        System.out.println("1 - Datos de entrada");
        System.out.println("Texto original: " + mensaje);
        System.out.println("Llave: \"" + llave + "\"");

        System.out.println("\n2 - Proceso");

        while (llave.length() < mensaje.size()){
            llave += llave;
        }
        llave = llave.substring(0, mensaje.size());


        System.out.println("\nCaracter\tASCII\tBinario");
        List<String> binMensaje = new ArrayList<>();
        for (Character c : mensaje) {
            int ascii = (int) c;
            String binario = Integer.toBinaryString(ascii);
            binMensaje.add(binario);
            System.out.println(c + "\t\t\t" + ascii + "\t\t" + binario);
        }

        System.out.println("\nCaracter\tASCII\tBinario");
        List<String> binLlave = new ArrayList<>();
        for (Character c : llave.toCharArray()) {
            int ascii = (int) c;
            String bin = Integer.toBinaryString(ascii);
            binLlave.add(bin);
            System.out.println(c + "\t\t\t" + ascii + "\t\t" + bin);
        }

        System.out.println("\nproceso\t\tResultado");
        List<Character> resultado = new ArrayList<>();
        for (int i = 0; i < mensaje.size(); i++) {
            int valorMensaje = (int) mensaje.get(i);
            int valorLlave = (int) llave.charAt(i);
            int xor = valorMensaje ^ valorLlave;
            String binario = String.format("%8s", Integer.toBinaryString(xor)).replace(' ', '0');
            System.out.println(binario + "\t" + xor);
            resultado.add((char) xor);
        }

        System.out.println("\n3 - Salida");
        System.out.print("[");
        for (int i = 0; i < resultado.size(); i++) {
            int valor = (int) resultado.get(i);
            System.out.print(valor);
            if (i < resultado.size() - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
        return resultado;
    }
}
