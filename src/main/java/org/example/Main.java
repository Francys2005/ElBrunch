package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner leerTeclado=new Scanner(System.in)
        System.out.printf("Listado de preguntas");

        System.out.printf("1. Aluna vez copiaste un codigo sin entender nada?");
        Boolean preguntaUno=leerTeclado.nextBoolean();


        System.out.printf("2. Haz usado chatgpt para todas tus tareas?");
        Boolean preguntaDos=leerTeclado.nextBoolean();

        System.out.printf("3. Cuantas veces has dicho mañana estudio eso?");
        String preguntaTres=leerTeclado.nextLine();

        System.out.printf("4. Te has rendido al intentar programar?");
        Boolean preguntaCuatro=leerTeclado.nextBoolean();

        System.out.printf("5. Has querido golpear a Juan Jose?");
        Boolean preguntaCinco=leerTeclado.nextBoolean();

        System.out.printf("6. Te han servido los 0.5 para algo?");
        Boolean preguntaSeis=leerTeclado.nextBoolean();

        System.out.printf("7. Has querido renunciar a la Juanfe?");
        Boolean preguntaSiete=leerTeclado.nextBoolean();

        System.out.printf("8. Le has copiado a tu compañera?");
        Boolean preguntaOcho=leerTeclado.nextBoolean();

        System.out.printf("9. Te quedaste almorzando los viernes y dijiste que no ibas a clase?");
        Boolean preguntaNueve=leerTeclado.nextBoolean();

        System.out.printf("10. Te imaginas programando en el futuro?");
        Boolean preguntaDiez=leerTeclado.nextBoolean();
        

   }

}