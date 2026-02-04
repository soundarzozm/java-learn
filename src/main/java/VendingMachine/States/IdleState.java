package VendingMachine.States;

import VendingMachine.VendingMachine;

public class IdleState extends State {
    @Override
    public void insertCoin(VendingMachine vendingMachine, double amount) {
    }

    @Override
    public void selectProduct(VendingMachine vendingMachine, int id) {
    }

    @Override
    public void dispense(VendingMachine vendingMachine) {
    }
}
