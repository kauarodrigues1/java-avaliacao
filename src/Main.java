import br.com.ecommerce.model.Avaliacao;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Avaliacao avaliacao = new Avaliacao();
        System.out.println("Digite o ID do Cliente: ");
        avaliacao.setIdCliente();

        entrada.nextLine();
    }
}