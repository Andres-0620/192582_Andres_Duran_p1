import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //pidiendo numeros
        System.out.println("Ingrese el primer numero: ");
        int numero1 = scanner.nextInt();
        System.out.println("Ingrese el segundo numero: ");
        int numero2 = scanner.nextInt();
        if (numero1>=numero2) {
            //calculando las operaciones requeridas
            float suma = numero1+numero2;
            float resta = numero1-numero2;
            System.out.println("La suma de esos numeros es: " +suma+ " y su resta es: " +resta);
        }
       if (numero1<numero2) {
            //calculando las operaciones requeridas
            int producto = numero1*numero2;
            float division = numero1/numero2;
            System.out.println("El producto de esos numeros es: " +producto+ " y su division es " +division );
        }
    }
}
