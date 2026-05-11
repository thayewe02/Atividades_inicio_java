package ExemplosQuestao;
import java.util.Scanner;

public class Pratica {
    public static void questao1() {
        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }
    }
    public  static void questao2 () {
    int[] numeros = {1, 2, 3, 4, 5, 6};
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
}

    public static void questao3() {
        String[] nomes = {"Thay", "Ewellin", "Santos"};
        for (String nome : nomes) {
            System.out.println("O nome é: " + nome);
        }
    }
    public static boolean questao4() {
    Scanner scan = new Scanner(System.in);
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

    public static void questao5() {
    int count = 0;
    while (count < 3) {//ao inves de 3 e 100
        System.out.println("Welcome to Java");
        count++;
    }
}
public static void questao6(){
    Scanner scan = new Scanner(System.in);
    while (true) {
    System.out.println("Digite 0 para sair");
    int digite = scan.nextInt();
    if (digite == 0) {
        break;

    }else{
        continue;
    }
  }
}
public static void questao7(){
        int a = 1;
        while (a < 20){
        a+=1;
        System.out.println(a);
        a++;
        }
}
public static void questao8() {
    int e = 1;
    int soma = 0;
    while (e <= 50) {
        soma += e;
        e++;
    }
    System.out.println(soma);
}
public static void questao9(){
    int o = 10;
    while (o >= 1) {
        System.out.println(o);
        o--;
    }
}
public static void questao10(){
        int u = 1;
        while (u <=10){
            System.out.println(u);
            u++;
  }
 }
}





