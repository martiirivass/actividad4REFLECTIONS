package Reflections.TP3;

import java.util.List;
import java.util.ArrayList;

public class main {

    // Metodo genérico que imprime cualquier lista
    public static <T> void imprimirLista(List<T> lista) {
        for (T elemento : lista) {
            System.out.println(elemento);
        }
    }

    public static void main(String[] args) {
        // 1. Lista de enteros
        List<Integer> listaEnteros = new ArrayList<>();
        listaEnteros.add(10);
        listaEnteros.add(20);
        listaEnteros.add(30);

        // 2. Lista de cadenas
        List<String> listaCadenas = new ArrayList<>();
        listaCadenas.add("Hola");
        listaCadenas.add("Muuundooo");
        listaCadenas.add("123");

        // 3. Usar el metodo genérico
        System.out.println("Lista de enteros:");
        imprimirLista(listaEnteros);

        System.out.println("\nLista de cadenas:");
        imprimirLista(listaCadenas);
    }
}
