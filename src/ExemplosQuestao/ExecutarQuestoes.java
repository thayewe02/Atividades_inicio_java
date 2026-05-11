package ExemplosQuestao;
import java.util.Scanner;
public class ExecutarQuestoes {
    public void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int[] numeros = {1, 2, 3, 4, 5, 6};
        ExeQuestoes.questao1(numeros);
        boolean encontrou = ExeQuestoes.questao2(numeros);
        ExeQuestoes.questao3(numeros);

       System.out.print(encontrou);
    }
}

