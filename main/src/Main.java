import java.util.Random;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //VARIABLES
        int contador = 0;
        int numeroIngresado = 0;


        Random random = new Random();
        //Sirve para que el usuario  ingrese el valor que se le pide
        Scanner teclado = new Scanner(System.in);
        //Genera un numero en aleatorio
        int numero = random.nextInt(100) +1;

        //Le damos una bienvenida al usuario y un mensaje de lo que tiene que hacer
        System.out.println("Bienvenido a Adivina el numero");
        System.out.println("Ingrese un numero del 1 al 100, tienes 3 oportunidades");
        System.out.println("¡Buena suerte!!!");
        System.out.println("Ingrese un numero");
        System.out.println(numero);


        for(int intentos = 1; intentos <= 3; intentos++){
            System.out.println("Tienes un intento mas");
            numeroIngresado = teclado.nextInt();
                if (numeroIngresado == numero){
                    System.out.println("Felicidades");
                    break;
                }else {
                    System.out.println("Error");

                }
                if(intentos == 3){
                    System.out.println("Se acabaron los intentos");
                    System.out.println("El numero era: "+numero);
                }


        }

    }
}