package practice_9.homework.reentrant_lock_task;

import java.util.concurrent.locks.ReentrantLock;

public class BankAccount {
    private final int id;
    private int balance;
    private final ReentrantLock lock = new ReentrantLock();

    public BankAccount(int id, int balance) {
        this.id = id;
        this.balance = balance;
    }

    public int getBalance() {
        return balance;
    }

    public void transfer(BankAccount target, int amount) {
        BankAccount first = this.id < target.id ? this : target;
        BankAccount second = this.id < target.id ? target : this;

        first.lock.lock();
        second.lock.lock();

        try {
            if (balance >= amount) {
                this.balance -= amount;
                target.balance += amount;

                System.out.println("Перевод со счета " + this.id + " на счет " + target.id + ": " + amount);
            } else {
                System.out.println("Недостаточно средств на счете " + this.id);
            }
        } finally {
            second.lock.unlock();
            first.lock.unlock();
        }
    }
}
