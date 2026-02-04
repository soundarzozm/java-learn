package VendingMachine.States;
import VendingMachine.VendingMachine;

public interface StateInterface {
    void insertCoin(VendingMachine vendingMachine, double amount);

    void selectProduct(VendingMachine vendingMachine, int id);

    void dispense(VendingMachine vendingMachine);
}
