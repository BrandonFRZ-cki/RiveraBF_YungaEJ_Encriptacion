package ups;

public class InvokerEncriptable<T>{
    private IEncriptable<T> algoritmo;

    public InvokerEncriptable(IEncriptable<T> algoritmo) {
        this.algoritmo = algoritmo;
    }
    public T encriptar(T dato) {
        return algoritmo.encriptar(dato);
    }
}
