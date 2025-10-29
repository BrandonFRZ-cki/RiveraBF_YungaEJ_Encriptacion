package ups;

public class EncriptadorDesplazamiento implements IEncriptable<String> {
    private int desplazamiento;

    public EncriptadorDesplazamiento(int desplazamiento) {
        this.desplazamiento = desplazamiento;
        System.out.println("____________________________________________________________");
        System.out.println("--------------- ALGORITMO POR DESPLAZAMIENTO ---------------");
        System.out.println("------------------------------------------------------------");
    }

    @Override
    public String encriptar(String dato) {
        String resultado = "";

        System.out.println("====== 1 - Datos de entrada");
        System.out.println("- Texto Original: " + dato);
        System.out.println("- Desplazamiento: " + desplazamiento);
        System.out.println("====== 2 - Proceso");
        System.out.println(" Letra Original | Desplazamiento (+"+desplazamiento+")");
        for (int i = 0; i < dato.length(); i++)
        {

            char letra = dato.charAt(i);
            System.out.print("        "+letra+"       |      ");
            char nuevaLetra = (char) (letra + desplazamiento);
            System.out.println(nuevaLetra);
            resultado += nuevaLetra;
        }

        System.out.println("====== 3 - Salida");
        return resultado;
    }
}