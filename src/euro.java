// moeda euro
public class euro extends moeda {

    private static final double TAXA = 6.00;

    public euro(double valor) {
        super(valor);
    }

    @Override
    public void info() {
        System.out.println("Euro - € " + valor);
    }

    @Override
    public double converter() {
        return valor * TAXA;
    }
}
