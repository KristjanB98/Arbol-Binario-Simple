import java.util.Scanner;

public class arbolBinarioSimple {

    // Nodo del árbol
    private static class Nodo {
        int valor;
        Nodo izquierdo;
        Nodo derecho;

        Nodo(int valor) {
            this.valor = valor;
            this.izquierdo = null;
            this.derecho = null;
        }
    }

    // Raíz
    private Nodo raiz;

    public arbolBinarioSimple() {
        this.raiz = null;
    }

    // Inserción de valores sin duplicados
    public void insertar(int valor) {
        raiz = insertarRec(raiz, valor);
    }

    private Nodo insertarRec(Nodo nodo, int valor) {
        if (nodo == null) {
            System.out.println("Insertando " + valor + " en el árbol.");
            return new Nodo(valor);
        }
        if (valor < nodo.valor) {
            nodo.izquierdo = insertarRec(nodo.izquierdo, valor);
        } else if (valor > nodo.valor) {
            nodo.derecho = insertarRec(nodo.derecho, valor);
        } else {
            // duplicado
            System.out.println("Valor " + valor + " ya existe. No puede insertar duplicados.");
        }
        return nodo;
    }

    // Buscar valor en el árbol
    public boolean buscar(int valor) {
        return buscarRec(raiz, valor);
    }

    private boolean buscarRec(Nodo nodo, int valor) {
        if (nodo == null) return false;
        if (valor == nodo.valor) return true;
        if (valor < nodo.valor) return buscarRec(nodo.izquierdo, valor);
        else return buscarRec(nodo.derecho, valor);
    }

    // Recorrido inorden
    public void recorridoInorden() {
        if (raiz == null){
            System.out.println("El árbol está vacío.");
            return;
        }
        System.out.print("Recorrido inorden: ");
        recorridoInordenRec(raiz);            // <-- llamada corregida
        System.out.println();
    }

    private void recorridoInordenRec(Nodo nodo) {
        if (nodo == null) return;
        recorridoInordenRec(nodo.izquierdo);
        System.out.print(nodo.valor + " ");   // <-- print para que quede en la misma línea
        recorridoInordenRec(nodo.derecho);
    }

    // Menú en consola
    public static void main(String[] args) {
        arbolBinarioSimple arbol = new arbolBinarioSimple();
        Scanner sc = new Scanner(System.in);
        int opcion = -1;

        while (opcion != 4) {
            mostrarMenu();
            System.out.print("Seleccione una opción: ");
            String linea = sc.nextLine().trim();

            try {
                opcion = Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Ingrese un número del 1 al 4.");
                System.out.println();
                continue;
            }

            switch (opcion){
                case 1:
                    System.out.print("Ingrese el número que desea insertar: ");
                    try {
                        int valor = Integer.parseInt(sc.nextLine().trim());
                        arbol.insertar(valor);
                    } catch (NumberFormatException e) {
                        System.out.println("Número inválido.");
                    }
                    break;
                case 2:
                    arbol.recorridoInorden();
                    break;
                case 3:
                    System.out.print("Ingrese el número a buscar: ");
                    try {
                        int buscado = Integer.parseInt(sc.nextLine().trim());
                        boolean existe = arbol.buscar(buscado);
                        if (existe) System.out.println("El número " + buscado + " existe en el árbol.");
                        else System.out.println("El número " + buscado + " NO existe en el árbol.");
                    } catch (NumberFormatException e) {
                        System.out.println("Número inválido.");
                    }
                    break;
                case 4:
                    System.out.println("Cerrando sesión con éxito.");
                    System.out.println("Saliendo de la App.");
                    break;
                default:
                    System.out.println("Opción no válida. Intente nuevamente.");
            }
            System.out.println();
        }
        sc.close();
    }

    private static void mostrarMenu() {
        System.out.println("**** Menú: Árbol Binario Simple ****");
        System.out.println("1) Insertar un número en el árbol");
        System.out.println("2) Mostrar recorrido inorden");
        System.out.println("3) Buscar número en el árbol");
        System.out.println("4) Salir");
    }
}
