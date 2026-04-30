//  moeda real 
public class real extends moeda {

    public real(double valor) {
        super(valor);
    }

    @Override
    public void info() {
        System.out.println("Real - R$ " + valor);
    }

    @Override
    public double converter() {
        return valor;
    }
}
