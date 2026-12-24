package practice_9.homework.reentrant_lock_task;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

public class BankAccount {
    private static final AtomicInteger idGenerator = new AtomicInteger(0);
    private final int id;
    private int balance;
    private final ReentrantLock lock = new ReentrantLock();

    public BankAccount(int balance) {
        this.id = idGenerator.incrementAndGet();
        this.balance = balance;
    }

    public int getBalance() {
        return balance;
    }

    public void transfer(BankAccount target, int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Сумма перевода должна быть положительной");
        }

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
