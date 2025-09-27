//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // int edad = 25;           // entero
        //double precio = 19.99;   // decimal
        //char inicial = 'J';      // carácter
        //boolean activo = true;   // booleano
        //String nombre = "Juan";
        //var nombre = "Juan";     // Java entiende que es String

        //Arrays
        // int[] edades ={}

        int edad = 34;
        String nombre = "Juan";
        double precio = 45.78;
        char caracter = '*';
        double[] calificaciones = {8, 5, 5, 9, 10};

        // ejemplo if
        int edad = 34;
        if (edad >= 34) {
            System.out.println("se cumple");
        }

        // ejemplo if else
        if (edad >= 34) {
            System.out.println("Se cumple");
        } else {
            System.out.println("no se cumple, edad: " + edad);
        }

        // ejemplo if else if
        if (edad > 34) {
            System.out.println("Se cumple");
        } else if (edad < 34) {
            System.out.println("tu edad: " + edad);
        } else  {
            System.out.println("tu edad: " + edad);
        }

        // ejemplo switch
        // Es útil para muchas comparaciones, es como un if-else-if pero mas ordenado
        int dia = 3;
        switch (dia) {
            case 1 -> System.out.println("Lunes");
            case 2 -> System.out.println("Martes");
            case 3 -> System.out.println("Miércoles");
            default -> System.out.println("Otro día");
        }

        // ejemplo for
        // ejecutar un bloque un número definido de veces, imprime del 1 al 5
        for (int i = 1; i <= 5; i++) {
            System.out.println("Número: " + i);
        }


        // ejemplo while
        // repetir mientras la condición sea verdadera, en este caso la condicion imprime del 1 al 5
        int contador = 1;
        while (contador <= 5) {
            System.out.println("Número: " + contador);
            contador++;
        }

        // ejemplo do-while
        // ejecuta al menos una vez, aunque la condición sea falsa, en este caso imprime "Valor: 6"
        // es util para pedir una contrasena hasta que sea correcta
        int numero = 6;
        do {
            System.out.println("Valor: " + numero);
            numero++;
        } while (numero <= 5);

        // ejemplo for-each
        // recorrer elementos de una colección/array
        // imprime las 3 frutas
        String[] frutas = {"Manzana", "Pera", "Uva"};
        for (String fruta : frutas) {
            System.out.println("Fruta: " + fruta);
        }

        // ejemplo break
        // break interrumpe el ciclo aunque la condición no haya terminado
        for (int i = 1; i <= 10; i++) {
            if (i == 5) {
                System.out.println("Se rompe el bucle en i = " + i);
                break; // Termina el ciclo aquí
            }
            System.out.println("i: " + i);
        }

        // ejemplo continue
        // continue salta la iteración actual y pasa a la siguiente. Muy útil cuando quieres ignorar ciertos casos dentro de un ciclo, sin detener todo
        // imprime:
        // Valor de i: 1
        //Valor de i: 2
        //Saltamos i = 3
        //Valor de i: 4
        //Valor de i: 5

        for (int i = 1; i <= 5; i++) {
            if (i == 3) {
                System.out.println("Saltamos i = " + i);
                continue; // Se salta el número 3
            }
            System.out.println("i: " + i);
        }

    }
}