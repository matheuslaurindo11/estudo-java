import javax.swing.JOptionPane;
import java.util.Scanner;


public class Aula1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        //** Locale.setDefault(Locale.US); para difinir padrao de ponto flutuante como ponto e não vírgula
        //System.out.println("Digite sua idade: ");
        int idade = Integer.parseInt(JOptionPane.showInputDialog("Digite sua idade:"));
        double altura = Double.parseDouble(JOptionPane.showInputDialog("Digite sua altura:"));
        System.out.println("Digite sua altura:");

        JOptionPane.showMessageDialog(null, "A idade digitada foi: " + idade + "\na Altura digitada foi:" + altura);
        //System.out.println("A idade digitada foi: " + idade);
        //System.out.println("A altura digitada foi: " + altura);
        ;
        sc.close();

    }

}

