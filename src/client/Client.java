package client;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

import common.ICalculator;

public class Client {

    public static void main(String[] args) {
        try {

            // 1) Conectar ao registry
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);

            // 2) Localizar serviço
            ICalculator calc = (ICalculator) registry.lookup("CalculatorService");

            Scanner scanner = new Scanner(System.in);

            while (true) {
                System.out.print("Type the operation (+, -, *, /) ou 'exit': ");
                String operacao = scanner.nextLine();

                if (operacao.equalsIgnoreCase("exit")) {
                    System.out.println("Exiting...");
                    break;
                }

                System.out.print("x: ");
                double x = Double.parseDouble(scanner.nextLine());

                System.out.print("y: ");
                double y = Double.parseDouble(scanner.nextLine());

                double resultado = 0;

                try {
                    switch (operacao) {
                        case "+":
                            resultado = calc.sum(x, y);
                            break;
                        case "-":
                            resultado = calc.sub(x, y);
                            break;
                        case "*":
                            resultado = calc.mul(x, y);
                            break;
                        case "/":
                            if (y == 0) {
                                System.out.println("Error: Division by 0!");
                                continue;
                            }
                            resultado = calc.div(x, y);
                            break;
                        default:
                            System.out.println("Invalid operation. Try again!");
                            continue;

                    }
                } catch (Exception e) {
                    System.out.println("Error in client side: " + e.getMessage());
                    e.printStackTrace();

                }

                System.out.println("Result: " + resultado);
                System.out.println();
            }

            scanner.close();

        } catch (Exception e) {
            System.out.println("Error in client side: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
