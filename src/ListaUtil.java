import java.util.Collections;
import java.util.List;

public class ListaUtil {

    public static <T extends Comparable<T>> void ordenarExibir(List<T> lista) {

        // ordena a lista
        Collections.sort(lista);

        // exibe os itens
        for (T item : lista) {
            System.out.println(item);
        }
    }
}