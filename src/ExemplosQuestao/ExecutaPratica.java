package ExemplosQuestao;
import java.util.Scanner;
public class ExecutaPratica {
    public static void main(String[] args) {
        try {
            Scanner scan = new Scanner(System.in);
            Pratica.questao1();
            Pratica.questao2();
            Pratica.questao3();
            Pratica.questao4();
            Pratica.questao5();
            Pratica.questao6();
            Pratica.questao7();
            Pratica.questao8();
            Pratica.questao9();
            Pratica.questao10();
        } catch (Exception e) {
            System.out.println("Erro: "+e);
        }
    }
}