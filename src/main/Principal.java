package main;
import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ListaEnlazada lista = new ListaEnlazada();

        System.out.print("¿Cuántos números deseas ingresar?: ");
        int n = scanner.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese el número " + (i + 1) + ": ");
            double valor = scanner.nextDouble();
            lista.insertar(valor);
        }

        double media = lista.calcularMedia();
        double desviacion = lista.calcularDesviacion();

        System.out.println("\nResultados:");
        System.out.println("Media: " + media);
        System.out.println("Desviación estándar: " + desviacion);

        scanner.close();
    }
}

class Nodo {
    double valor;
    Nodo siguiente;

    public Nodo(double valor) {
        this.valor = valor;
        this.siguiente = null;
    }
}

class ListaEnlazada {
    Nodo cabeza;

    public ListaEnlazada() {
        this.cabeza = null;
    }

    public void insertar(double valor) {
        Nodo nuevo = new Nodo(valor);

        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo actual = cabeza;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
        }
    }

    public double calcularMedia() {
        double suma = 0;
        int contador = 0;
        Nodo actual = cabeza;

        while (actual != null) {
            suma += actual.valor;
            contador++;
            actual = actual.siguiente;
        }

        if (contador == 0) return 0;
        return suma / contador;
    }

    public double calcularDesviacion() {
        double media = calcularMedia();
        double suma = 0;
        int contador = 0;
        Nodo actual = cabeza;

        while (actual != null) {
            suma += Math.pow(actual.valor - media, 2);
            contador++;
            actual = actual.siguiente;
        }

        if (contador < 2) return 0;
        return Math.sqrt(suma / (contador - 1));
    }
}
