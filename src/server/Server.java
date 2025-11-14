package server;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

import common.ICalculator;

public class Server {
    public static void main(String[] args) {
        try {
            System.out.println("Starting server RMI...");

            ICalculator calculator = new Calculator();

            Registry registry = LocateRegistry.createRegistry(1099);

            registry.rebind("CalculatorService", calculator);

            System.out.println("Server ready! Service registered as 'CalculatorService'.");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
