package VendingMachine;

import VendingMachine.Models.Inventory;
import VendingMachine.States.IdleState;
import VendingMachine.States.State;

public class VendingMachine {
    private State currentState;
    private Inventory inventory;

    public VendingMachine() {
        this.currentState = new IdleState();
        this.inventory = new Inventory();
    }

    public void insertMoney(double amount) {
        currentState.insertCoin(this, amount);
    }

    protected void setCurrentState(State state) {
        this.currentState = state;
    }
}
