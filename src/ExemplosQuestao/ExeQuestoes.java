package ExemplosQuestao;

import java.util.Scanner;
public class ExeQuestoes {

    public static void questao1(int[] numeros){
        int soma = 0;
        int produto = 1;
        int indice = 0;
        for (int numero : numeros) {
            soma += numero;
            produto *= numero * indice;
            indice++;
        }
        System.out.println("Soma: " + soma);
        System.out.println("Produto: " + produto);


        //Exemplo
        String[] animais = {"dog", "cat", "horse"};
        int a = 0;
        for (String animal : animais){
            if (animal.equalsIgnoreCase("horse")){
                System.out.println("indice: "+ a);}
            a+=1;
        }
    }
    public static boolean questao2(int[]numeros) {
        Scanner scan = new Scanner(System.in);
//      Questao 2
        int[] numeross = {1, 2, 3, 4, 5, 6, 7};
        System.out.println("\nDigite um numero:");
        int dizer = scan.nextInt();
        for (int a : numeross) {
            if (a == dizer) {
                System.out.println("Encontrado");
                return true;
            }
        }
        System.out.println("Numero não achado");
        return false;
    }

public static void questao3(int[] numeros){
    int a = 1;
    while (a < 20){
        a+=1;
        System.out.println(a);
        a++;
    }
    int e = 1;
    int soma = 0;
    while (e<= 50){
        soma += e;
        e++;
    }
    System.out.println(soma);
}}

