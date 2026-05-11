package ExemplosQuestao;
import java.util.Scanner;

public class QuestoesDaAula {
    public static void main(String []args){
        try{
            Scanner scan = new Scanner(System.in);
//        String[] nomes = new String[5];
//        nomes[0] = "Thay";
//            int [] numeros = {10,20,30,40,50};
//            System.out.println(numeros[1]);
//            System.out.println(numeros[3]);
//
//            int [] numero = {5, 10,15,20,25};
//            numero[2]= 100;
//            System.out.println(numero[2]);


//            int [] numero = {3, 6, 9, 12, 15};
//            System.out.println(numero.length);
//            int soma = numero[0] + numero[numero.length-1];
//            System.out.println(soma);

//            int [] numero = {3, 6, 9, 12, 15};
//            if (numero[1] == numero[3]){
//                System.out.println("Sao iguais");}
//            else{
//                System.out.println("Nao sao iguais");}
//
//            int [] numero = {3, 6, 9, 12, 15};
//            System.out.println(numero[1]- numero[2]);
//            for (int i =0; i<=5; i++)
//        for (int i =0; i<=5; i+=1)
//        {System.out.println(i);}
//            for (int i =5; i>=0; i--)
//            {System.out.println(i);}
//            String[] nomes = {"Thay", "Ewellin", "Caua"};
//            for (int i =0; i<=nomes.length-1; i++){
//                System.out.println(nomes[i]);
//            }
//            int soma = 0;
//            for (int i= 1; i<=10; i++){
//                soma +=i;
//            }
//            System.out.println("O resultado e "+ soma);

//            for (int a=5; a>=0; a--){
//                System.out.println(a);
//            }
//            int multiplicacao = 1;
//            for (int i =1; i<=10; i ++){
//                multiplicacao = i*3;
//                System.out.println("3x"+i+"="+multiplicacao);
//            }
            System.out.println("Digite um numero:");
            int numero = scan.nextInt();
            int multiplicacao = 1;
            for(int i = numero; i>=1; i--) {
                multiplicacao *= i;
            }
            System.out.println(multiplicacao);

//            for (int i=2; i<=10; i++){
//                if (i % 2 == 0){
//                System.out.println("O numero e:"+i);
//            }}
//            System.out.println("Digite um numero:");
//            int numeros = scan.nextInt();
//            int produto = 1;
//            for (int i = numeros; i >= 1; i--){
//                produto *= i;
//            }
//            System.out.println(produto);




        }catch (Exception e){
            System.out.println("Erro: "+ e.getMessage());
        }
    }
}
//public static void main(String[]args) {
////
//        Scanner scanner = new Scanner(System.in);
////           int resultado = 10 / 2;
////           int[] num = {1, 3, 4, 5, 2};
////           int resultad = num[4]/1;
////           System.out.println(resultad);
////
////
////           String[] frutas = {"uva", "kiwi", "maça"};
////           for ( int i = 0; i < frutas.length; i++){
////               System.out.println((i +1)+"-" + frutas[i]);
////           }
////           System.out.println("Qual fruta deseja escolher?");
////           int fruta = scanner.nextInt();
////
////           System.out.println("A fruta escolhida foi " + frutas [fruta-1]);
////             try {
////                 System.out.println("Digite sua idade");
////                 int idade = scanner.nextInt();
////                 if (idade < 0 || idade > 150) {
////                     System.out.println("Idade invalida.");}
////                 }catch (Exception e) {
////                     System.out.println("Erro: "+ e.getMessage());
////
////                 }
//
////        try {
////            System.out.println("Qual é a temperatura em graus celcius: ");
////            int grau = scanner.nextInt();
////            if (grau >= 40) {
////                System.out.println("Extremamente quente");
////            } else if (grau >= 30 || grau == 39) {
////                System.out.println("Quente");
////            } else if (grau >= 20 || grau == 29) {
////                System.out.println("Agradavel");
////            } else if (grau >= 10 || grau == 19) {
////                System.out.println("Frio");
////            } else if (grau < 10) {
////                System.out.println("Muito frio");
////            }
////
////        } catch (Exception e) {
////            System.out.println("Erro: " + e.getMessage());
////        }
////    }
////
////        try {
////            System.out.println("Qual sua media final?");
////            double nota = scanner.nextDouble();
////            System.out.println("Entregou todos os tarbalhos sim/nao?");
////            String trabalho = scanner.next().toUpperCase();
////
////            if (nota >= 90 && trabalho.equals("SIM")) {
////                System.out.println("Excelente");}
////
////            else if (nota >= 70 && nota <= 89 && trabalho.equals("SIM")) {
////                System.out.println("Bom");}
////
////            else if (nota >= 50 && nota <= 69 || trabalho.equals("NAO")) {
////                System.out.println("Satisfatorio");}
////
////            else if (nota<50) {
////                System.out.println("Insuficiente");}
////
////        }catch (Exception e){
////            System.out.println("Erro:" + e.getMessage());
////        }
////        }}
//
//    }
//    }
