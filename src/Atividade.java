import java.util.Scanner;

public class Atividade {


    public static void main(String[] args) {

        System.out.println("Seja bem vindo, deseja iniciar o sistema?\n");
        System.out.println("Digite 1 para continuar e 2 para voltar:\n");

        
            int questao=0;
            Scanner scanner = new Scanner(System.in);
            questao= scanner.nextInt();

        if(questao==1) {
            int opcao=1;
            do {
                String frase="aa";
                System.out.println("Você optou por continuar, por favor, digite uma frase para contunar:\n");
                frase = scanner.nextLine();
                frase = scanner.nextLine();
                System.out.println("você digitou a frase: " + frase + "\n");
                System.out.println("Agora iniciaremos a calculadora\n");
                calculadora();
                System.out.println("Deseja continuar?\n");
                opcao = scanner.nextInt();
            } while (opcao == 1);
            System.out.println("Obrigado por utilizar o nosso sistema, espero que tenha gostado.");

        } else if (questao==2){
            System.out.println("Obrigado por utilizar o nosso sistema, espero que tenha gostado.");

        }else{
            System.out.println("resposta invalida");}
    }




    public static void calculadora(){ System.out.println("Seja bem vindo, vamos iniciar realizando uma tabuada\n");
        System.out.println("Por favor, escolha o número que será calculado até a decima casa\n");

        //número base para a tabuada//
        Scanner scanner = new Scanner(System.in);
        int NB=scanner.nextInt();
        System.out.println("O valor digitado foi"+NB+" seguiremos com a tabuada\n");
        int NM = 1;//número multiplicador para a tabuada//

        do

        {
            int R = NB * NM;
            System.out.println(R);
            NM = NM + 1;
        }while(NM<11);
    }
    
}
