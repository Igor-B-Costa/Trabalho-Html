// moeda dolar 
public class dolar extends moeda {

    private static final double TAXA = 5.00;

    public dolar(double valor) {
        super(valor);
    }

    @Override
    public void info() {
        System.out.println("Dólar - US$ " + valor);
    }

    @Override
    public double converter() {
        return valor * TAXA;
    }
}
