package common;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface ICalculator extends Remote {

    double sum(double x, double y) throws RemoteException;

    double sub(double x, double y) throws RemoteException;

    double mul(double x, double y) throws RemoteException;

    double div(double x, double y) throws RemoteException;

}
