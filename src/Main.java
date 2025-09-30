//EJERCICIOS REPASO PROGRAMACION
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scin=new Scanner(System.in);
        //Scanner scout=new Scanner(System.out);
        //EJERCICIO 1
        /*
        int[] numeros = new int [5];
        for(int i=0;i<5;i++){
            int i1=i+1;
            System.out.println("Introduzca "+i1+"º número");
            numeros[i]=scin.nextInt();
            scin.nextLine();
        }
        boolean resultado = hayUnNegativo(numeros);
        if(resultado){
            System.out.println("Hay un negativo");
        }else{
            System.out.println("No hay un negativo");
        }

        //EJERCICIO 1 FIN
        //EJERCICIO 2
        int num2=0;
        do {
            System.out.println("Introduzca número a comprobar");
            num2 = scin.nextInt();
            scin.nextLine();
            if (num2 % 3 == 0) {
                System.out.println("Es múltiplo de 3");
            } else {
                System.out.println("No es múltiplo de 3");
            }
        }
        while(num2!=-1);
        System.out.println("Proceso finalizado por introducción de -1");
        //EJERCICIO 2 FIN
        //EJERCICIO 3
        int[] numeros = new int [5];
        for(int i=0;i<5;i++){
            int ip1 =i+1;
            System.out.println("Introduzca "+ ip1 +"º número");
            numeros[i]=scin.nextInt();
            scin.nextLine();
        }
        for(int i=5;i>0;i--){
            int im1=i-1;
            System.out.println(numeros[im1]);
        }
        //EJERCICIO 3 FIN
         */
        //EJERCICIO 4
        System.out.println("Introduzca palabra");
        String palabra3=scin.nextLine();
        char[] chars3= palabra3.toCharArray();
        System.out.println("Tu palabra al revés:");
        for(int i=0;i<chars3.length;i++) {
            System.out.print(chars3[chars3.length-i-1]);
        }
        char letra4a;
        char letra4b;
        boolean palindromo4=true;
        for(int i=0;i<chars3.length;i++) {
            letra4a=chars3[i];
            letra4b=chars3[chars3.length-i-1];
            if (letra4a!=letra4b) {
                palindromo4 = false;
                break;
            }
        }
        if(palindromo4){
            System.out.println("\nEs palíndromo");
        }else{
            System.out.println("\nNo es palíndromo");
        }
        //EJERCICIO 4 FIN





    }//public static void main



    //FUNCION EJERCICIO 1
    public static boolean hayUnNegativo(int[] nums) {
        for(int i=0;i<nums.length;i++){
            if(nums[i]<0){

                return true;
            }
        }
        return false;
    }//hayUnNegativo
    //FUNCION EJERCICIO 1 FIN



}//public class Main