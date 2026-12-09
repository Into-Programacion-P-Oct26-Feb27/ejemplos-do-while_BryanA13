/*
 Al ejecutar el siguiente código, el usuario puede salir del ciclo cuando
ingrese las siguientes opciones
s
si
yes
y

 */
package ejemplos02;

import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author reroes
 */
public class Ejemplo02 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);
        String cadenaFinal = "";
        double nota;
        boolean bandera = true;
        String salida;
        do {
            System.out.println("Ingrese calificación");
            nota = entrada.nextDouble();
            cadenaFinal = String.format("%s%.2f\n", cadenaFinal, nota);
            entrada.nextLine(); // limpieza de buffer

            System.out.println("Ingrese ( s o y o si o yes) si desea salir del ciclo ");
            salida = entrada.nextLine();

            switch (salida) {
                case "s":
                    bandera = false;
                    break;

                case "si":
                    bandera = false;
                    break;

                case "y":
                    bandera = false;
                    break;

                case "yes":
                    bandera = false;
                    break;

                default:
                    bandera = true;
            }

        } while (bandera); // (bandera==true)

        System.out.printf("Listado de Notas\n%s\n", cadenaFinal);
    }
}
/*
Con un switch le otrogue que tenga un valor en 4 casos, y si ingresa otor valor
que no sea de los 4 propuestos bandera no cambia el valor a falso, queda como 
verdadera. 
*/