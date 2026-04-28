package principal;

import javax.swing.JOptionPane;

public class Principal {

    public static void main(String[] args) {
        boolean validar = true;
        do{
            try {
                int n1 = Integer.parseInt(JOptionPane.showInputDialog("Digite o numero 1: "));
                int n2 = Integer.parseInt(JOptionPane.showInputDialog("Digite o numero 2: "));
                int n = 0;

                n = n1 / n2;
                System.out.println("O resultado é: " + n);
                validar = true;
            } catch (java.lang.ArithmeticException e) {
                JOptionPane.showMessageDialog(null,"Erro ao dividir um numero por zero!\n(Digite novamente os números)");
                validar = false;
            } 
        } while(validar == false);
        
        
    }
}
