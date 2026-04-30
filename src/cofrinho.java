import java.util.ArrayList;

//polimorfismo para guardar as moedas

public class cofrinho {
     // lista das moedas
    private ArrayList<moeda> moedas = new ArrayList<>();
    //adiciona moeda
    public void adicionar(moeda m) {
        moedas.add(m);
        System.out.println("Moeda adicionada!");
    }
    // remove moeda
    public void remover(moeda m) {
        moedas.remove(m);
        System.out.println("Moeda removida!");
    }
    // lista das moedas
    public void listar() {
        if (moedas.isEmpty()) {
            System.out.println("Cofrinho vazio!");
            return;
        }

        System.out.println("\nMoedas no cofrinho:");
        for (moeda m : moedas) {
            m.info();
        }
    }
    // converter e somar 
    public double totalConvertido() {
        double total = 0;
        for (moeda m : moedas) {
            total += m.converter();
        }
        return total;
    }

    public ArrayList<moeda> getMoedas() {
        return moedas;
    }
}
