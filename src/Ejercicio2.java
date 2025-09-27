import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args){
        Scanner scanner = new Scanner (System.in);
          //Pedir las notas
        System.out.println("Digite su primera nota");
        float Nota1 = scanner.nextFloat();
        System.out.println("Digite su segunda nota");
        float Nota2 = scanner.nextFloat();
        System.out.println("Digite su tercera nota");
        float Nota3 = scanner.nextFloat();

        while ((Nota1<10.0 && Nota1>0.0)&&(Nota2<10.0 && Nota2>0.0)&&(Nota3<10.0 && Nota3>0.0)) {
            float Promedio = (Nota1+Nota2+Nota3)/3; //Calculando el promedio de las notas
        System.out.print("Su promedio es: " + Promedio);
            if (Promedio>=7.0) {
            System.out.println("Estado: Promocionado");
        }
         if (Promedio<=4.0 && Promedio<7.0) {
            System.out.println("Estado: Regular");
        }
         if (Promedio<7) {
            System.out.println("Estado: Reprobado");
        } 
        }
        System.out.println("Una nota no es valida");



       }
        
    }