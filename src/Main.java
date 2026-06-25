import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Produto> produtos = new ArrayList<>();

        produtos.add(new Produto("Notebook", 3500.0));
        produtos.add(new Produto("Mouse", 80.0));
        produtos.add(new Produto("Teclado", 150.0));
        produtos.add(new Produto("Monitor", 1200.0));

        ListaUtil.ordenarExibir(produtos);
    }
}