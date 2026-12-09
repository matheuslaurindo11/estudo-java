import java.util.Scanner;

public class Aula1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);



        //** Locale.setDefault(Locale.US); para difinir padrao de ponto flutuante como ponto e não vírgula
        //**String sobrenome;
        System.out.println("Digite sua idade: ");
        int idade = sc.nextInt();
        System.out.println("Digite sua altura:");
        double altura = sc.nextDouble();


        System.out.println("A idade digitada foi: " + idade);
        System.out.println("A altura digitada foi: "+ altura);
        sc.close();

    }
}
