//*Ejercicio 1: "Cálculo de Salarios Básicos"
//
//Contexto: Basándote en la lógica que usas para clases como Traballador2, vamos a modelar una pequeña lógica de nóminas muy sencilla antes de meterla dentro de objetos.
//
//Enunciado:
//Escribe un programa en Java (puedes meter el código dentro de un método main) que haga lo siguiente:
//
//    Solicite al usuario por teclado (usando Scanner) el nombre de un trabajador, el número de horas trabajadas esta semana y el precio por hora (puede tener decimales).
//
//    Calcule el salario bruto semanal (horas multiplicadas por el precio por hora).
//
//    Si el salario bruto es superior a 500€, se le debe aplicar una retención (impuesto) del 10%. Si es igual o inferior, no se le aplica ninguna retención (0%).
//
//    Muestre por pantalla el resumen con el formato:
//    Trabajador: [Nombre] | Salario Bruto: [X]€ | Retención: [Y]€ | Salario Neto: [Z]€

import java.util.Scanner;
public class Calculo {
    public static void main(String[] args){
        Scanner teclado = new Scanner(System.in);
        System.out.println("Dame tu nombre: ");
        String nombre = teclado.nextLine();
        System.out.println("Cuantas horas trabajar: ");
        int horas = teclado.nextInt();
        System.out.println("Cuanto cobras por horas: ");
        double precio = teclado.nextDouble();
        double salario_bruto = horas * precio;
        double retencion = 0;
        if (salario_bruto > 500){
             retencion = salario_bruto % 10;
        } else {
             retencion = 0;
        }
        double neto = salario_bruto - retencion;
        System.out.println("Trabajador: " + nombre + "| Salario Bruto: " + salario_bruto +"€ | Retención" + retencion + "| Salario Neto: " + neto+"€");
    }
}
