package ups;

public class InvokerEncriptable<T>{
    private IEncriptable<T> algoritmo;

    public InvokerEncriptable(IEncriptable<T> algoritmo) {
        this.algoritmo = algoritmo;
    }
    public void encriptar(T dato) {
        algoritmo.encriptar(dato);
    }
}
