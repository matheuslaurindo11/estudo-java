import javax.swing.JOptionPane;
import java.util.Scanner;


public class Aula1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double idade = Double.parseDouble(JOptionPane.showInputDialog("Digite sua idade:  "));
        //JOptionPane.showMessageDialog(null,"Digite sua idade "  + idade);
        double altura = Double.parseDouble(JOptionPane.showInputDialog("Digite sua altura :"));
        //JOptionPane.showMessageDialog(null,"Digite sua altura  " + altura);


        System.out.println("Digite aqui sua idade");

        JOptionPane.showMessageDialog(null, "A idade digitada foi: " + idade + "\n A Altura digitada foi:" + altura);
        JOptionPane.showMessageDialog(null, "A idade digitada foi:" + idade);
        JOptionPane.showMessageDialog(null, "A altura digitada foi: " + altura);
        System.out.println("A idade digitada foi: " + idade);
        System.out.println("A altura digitada foi: " + altura);


        sc.close();

    }

}

