package principal;

import javax.swing.JOptionPane;
import model.MediaAritmetica;

public class Principal {

    public static void main(String[] args) {

//Declarar a instância ao objeto
        MediaAritmetica med1 = new MediaAritmetica();
//Entrada
        med1.setA1(Double.parseDouble(JOptionPane.showInputDialog("Digite a nota de A1: ")));
        med1.setA2(Double.parseDouble(JOptionPane.showInputDialog("Digite a nota de A2: ")));
        med1.setA3(Double.parseDouble(JOptionPane.showInputDialog("Digite a nota de A3: ")));
//Saída
        JOptionPane.showMessageDialog(null, "A média de notas foi de: " + med1.getMedia());
    }
}
