// Integrantes: Santiago Villalobos, Millen Polo, Adalberto Castro

package ordenarpila;

import java.util.Stack; // Importamos lo que necesitamos para que las pilas funcionen en Java

public class OrdenarPila {

    // Método que recibe la pila que queremos ordenar y nos devuelve una pila de tipo Integer
    public static Stack<Integer> ordenar(Stack<Integer> pilaOriginal) {
        
        // Creamos nuestra única herramienta permitida. Empezamos con esta pila vacía.
        Stack<Integer> pilaAuxiliar = new Stack<>();

        // Revisamos si la pilaOriginal NO está vacía para empezar a trabajar
        while (!pilaOriginal.isEmpty()) {
            
            // Agarramos el elemento del tope, lo 'eliminamos' y lo guardamos en la variable temp
            int temp = pilaOriginal.pop();

            // Condición doble: revisa que la auxiliar tenga algo Y que su tope sea mayor a nuestro temp
            while (!pilaAuxiliar.isEmpty() && pilaAuxiliar.peek() > temp) {
                // Si es mayor, lo agarramos y lo metemos de regreso en la original.
                // Básicamente estamos sacando los números más grandes del camino para hacer espacio.
                pilaOriginal.push(pilaAuxiliar.pop());
            }
            
            // Colocamos nuestra variable temp en el tope de la pilaAuxiliar ya acomodada
            pilaAuxiliar.push(temp);
        }
        
        // Devolvemos la pilaAuxiliar ya totalmente ordenada
        return pilaAuxiliar;
    }

    public static void main(String[] args) {
        // Declaramos nuestra pila original
        Stack<Integer> pilaOriginal = new Stack<>();
        
        // La llenamos empujándole varios números desordenados
        pilaOriginal.push(34);
        pilaOriginal.push(3);
        pilaOriginal.push(31);
        pilaOriginal.push(98);
        pilaOriginal.push(92);
        pilaOriginal.push(23);

        // Imprimimos la pila desordenada para verla primero
        System.out.println("Pila Original (antes de ordenar): " + pilaOriginal);

        // Le asignamos a esta nueva variable lo que nos devuelva el método
        Stack<Integer> pilaOrdenada = ordenar(pilaOriginal);

        // Imprimimos el resultado final
        System.out.println("Pila Ordenada (tope a la derecha): " + pilaOrdenada);
    }
}