package server;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

import common.ICalculator;

public class Calculator extends UnicastRemoteObject implements ICalculator {

    protected Calculator() throws RemoteException {
        super();
    }

    @Override
    public double sum(double x, double y) throws RemoteException {
        System.out.println("Computing: " + x + " + " + y);
        return x + y;
    }

    @Override
    public double sub(double x, double y) throws RemoteException {
        System.out.println("Computing: " + x + " - " + y);
        return x - y;
    }

    @Override
    public double mul(double x, double y) throws RemoteException {
        System.out.println("Computing: " + x + " * " + y);
        return x * y;
    }

    @Override
    public double div(double x, double y) throws RemoteException {
        System.out.println("Computing: " + x + " / " + y);
        if (y == 0) {
            throw new ArithmeticException("Invalid operation. Division by 0.");
        }
        return x / y;
    }
}
