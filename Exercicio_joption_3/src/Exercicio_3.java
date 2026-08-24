import javax.swing.JOptionPane;

public class Exercicio_3{

    public static void main(String[] args) {

        int numero = Integer.parseInt(
            JOptionPane.showInputDialog("Digite um número:")
        );

        String tabuada = "";

        for (int i = 1; i <= 10; i++) {

            tabuada = tabuada + numero + " x " + i + " = " + (numero * i) + "\n";

        }

        JOptionPane.showMessageDialog(null, tabuada);

    }
}