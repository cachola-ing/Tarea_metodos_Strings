/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication30;

import java.util.Scanner;

/**
 *
 * @author Carlos Antonio
 */
public class JavaApplication30 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
      // String nuevoResultado = MiReplace();
       // System.out.println("la nueva cadena es: " + nuevoResultado);//primer metodo
      /* Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese un numero: ");
        int numero = scanner.nextInt();
        int resultado = factorial(numero);
        System.out.println("el factorial de " + numero  + "  es " + resultado); *///segundo metodo
        //Mensajes();  ---> Tercer metodo
       /* int resultadoPromedio = Promedios();
        System.out.println("su promedio es de: " + resultadoPromedio);*/ // ----> cuarto metodo
       /* System.out.println("Ingrese la nota que desea evaluar: ");
        int nota = scanner.nextInt();
        
        boolean resultado = AprobadoReprobado(nota);
        if(resultado == true){
            System.out.println("Usted ha aprobado");
        }else{
            System.out.println("Usted ha reprobado");*/
        System.out.println("Ingrese su cadena principal: ");
        String cadenaPrincipal = scanner.nextLine();
        
        System.out.println("Ingrese la subcadena a buscar: ");
        String subCadena = scanner.nextLine();
        
        boolean resultado = miContains(cadenaPrincipal, subCadena);
        
        if(resultado == true){
            System.out.println("la cadena principal si contiene la subcadena");
        }else{
            System.out.println("la cadena principal no contiene la subcadena");
        }
    }//fin del main
    public static String MiReplace(){
        System.out.println("Ingrese una cadena: ");
        Scanner scanner = new Scanner(System.in);
        String cadena = scanner.nextLine();
        System.out.println("Ingrese el caracter que desea reemplazar: ");
        char caracterAnterior = scanner.next().charAt(0);
        System.out.println("Ingrese el caracter por el que lo desea reemplazar: ");
        char caracterNuevo = scanner.next().charAt(0);
        String nuevaCadena = "";
        
        for(int i = 0; i< cadena.length(); i++){
            char letraActual = cadena.charAt(i);
            if(letraActual == caracterAnterior){
                nuevaCadena = nuevaCadena + caracterNuevo;  
                
            }else{
                 nuevaCadena = nuevaCadena + letraActual;
                
            }
            
        }
       return nuevaCadena; 
    }
    public static int factorial(int n){
        int factorial = 1;
        for(int i = 1; i <= n; i++){
            factorial = factorial * i;
        }
       return factorial; 
    }
    public static void Mensajes(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese una cadena para imprimir en pantalla: ");
        String cadena = scanner.nextLine();
        System.out.println("Su cadena es "+ cadena);
        
    }
    public static int Promedios(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese la primera nota: ");
        int nota1 = scanner.nextInt();
        System.out.println("Ingrese la segunda nota: ");
        int nota2 = scanner.nextInt();
        System.out.println("Ingrese la tercera nota: ");
        int nota3 = scanner.nextInt();
        System.out.println("Ingrese la cuarta nota: ");
        int nota4 = scanner.nextInt();
        
        int promedio = (nota1 + nota2 + nota3 + nota4)/4;
        
        return promedio;
    }
    public static boolean AprobadoReprobado(int nota){
       
        if(nota >= 60){
            return true;
        }else{
            return false;
        }
        
    }
    public static boolean miContains(String cadenaPrincipal,String subCadena){
        if(cadenaPrincipal.contains(subCadena)){
            return true;
        }else{
            return false;
        }
    }
}//fin de la clase
