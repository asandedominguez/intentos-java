//*Enunciado:
//Modifica o crea un nuevo programa que calcule la nota media de un alumno:
//
//    Pide al usuario el nombre del alumno.
//
//    El programa debe pedirle al usuario 3 notas (pueden tener decimales).
//
//    Control de errores (Bucle indefinido): Si el usuario introduce una nota que NO esté entre 0 y 10, el programa debe mostrar un error ("Nota inválida") y volver a pedir esa misma nota utilizando un bucle hasta que introduzca una correcta.
//
//    Al final, calcula la nota media y muestra un mensaje por pantalla:
//
//        Si la media es menor que 5: [Nombre] ha suspendido con un [Media].
//
//        Si la media es un 5 o más: [Nombre] ha aprobado con un [Media].

import java.util.Scanner;

public class bucles {
    public static void main(String[] args){
        Scanner teclado = new Scanner(System.in);

        // 1. Pedir el nombre del alumno
        System.out.print("Dime tu nombre: ");
        String nombre = teclado.nextLine();

        // Declaramos las variables de las notas fuera de los bucles
        double nota1, nota2, nota3;

        // 2 y 3. Pedir las 3 notas con su respectivo control de errores independiente

        // Control de errores para la Nota 1
        do {
            System.out.print("Nota del 1º examen: ");
            nota1 = teclado.nextDouble();
            if (nota1 < 0 || nota1 > 10) {
                System.out.println("Nota inválida. Debe estar entre 0 y 10.");
            }
        } while (nota1 < 0 || nota1 > 10);

        // Control de errores para la Nota 2
        do {
            System.out.print("Nota del 2º examen: ");
            nota2 = teclado.nextDouble();
            if (nota2 < 0 || nota2 > 10) {
                System.out.println("Nota inválida. Debe estar entre 0 y 10.");
            }
        } while (nota2 < 0 || nota2 > 10);

        // Control de errores para la Nota 3
        do {
            System.out.print("Nota del 3º examen: ");
            nota3 = teclado.nextDouble();
            if (nota3 < 0 || nota3 > 10) {
                System.out.println("Nota inválida. Debe estar entre 0 y 10.");
            }
        } while (nota3 < 0 || nota3 > 10);

        // 4. Calcular la nota media
        double media = (nota1 + nota2 + nota3) / 3;

        // Mostrar el mensaje final según corresponda (corregida la ortografía de "ha")
        System.out.println(); // Salto de línea estético
        if (media < 5){
            System.out.println(nombre + " ha suspendido con un " + media);
        } else {
            System.out.println(nombre + " ha aprobado con un " + media);
        }

        teclado.close(); // Buena práctica: cerrar el Scanner al terminar
    }
}
