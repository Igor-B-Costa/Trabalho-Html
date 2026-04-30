// classe abstrata 
public abstract class moeda {

    protected double valor;

    public moeda(double valor) {
        this.valor = valor;
    }

    public abstract void info();

    public abstract double converter();
}
