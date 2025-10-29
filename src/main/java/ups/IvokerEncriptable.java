package ups;

public class IvokerEncriptable <T>{
    private IEncriptable<T> algoritmo;

    public IvokerEncriptable(IEncriptable<T> algoritmo) {
        this.algoritmo = algoritmo;
    }
    public void encriptar(T dato) {
        algoritmo.encriptar(dato);
    }
}
