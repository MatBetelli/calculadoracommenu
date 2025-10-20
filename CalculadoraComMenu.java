import java.util.Scanner;

public class CalculadoraComMenu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("/n=== CALCULADORA ===");
            System.out.println("1) Fazer um cálculo");
            System.out.println("0) Sair");
            System.out.println("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            if (opcao == 1) {
                System.out.print("Digite o primeiro número: ");
                double a = sc.nextDouble();
                System.out.print("Digite o segundo número: ");
                double b = sc.nextDouble();
                sc.nextLine();

                System.out.print("Digite a operação (+, -, *, /): ");
                String op = sc.nextLine();

                double resultado = 0;
                boolean valido = true;

                switch (op) {
                    case "+":
                    resultado = a + b;
                    break;
                    case "-":
                    resultado = a - b;
                    break;
                    case "*":
                    resultado = a * b;
                    break;
                    case "/":
                    if (b == 0) {
                        System.out.println("Erro: divisão por zero!");
                        valido = false;
                        } else {
                            resultado = a / b;
                            }
                            break;
                            default:
                            System.out.println("Operação inválida!");
                            valido = false;
                           }

                if (valido) {
                    System.out.println("Resultado: " + resultado);
                }
            } else if (opcao == 0) {
                System.out.println("Saindo...");
            } else {
                System.out.println("Opção inválida!");
            }
        }

        sc.close();
        System.out.println("Programa encerrado com sucesso!");
    }
}