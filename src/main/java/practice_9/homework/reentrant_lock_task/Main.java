package practice_9.homework.reentrant_lock_task;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        BankAccount account1 = new BankAccount(1, 1000);
        BankAccount account2 = new BankAccount(2, 1000);

        Thread t1 = new Thread(() -> account1.transfer(account2, 200));
        Thread t2 = new Thread(() -> account2.transfer(account1, 300));
        Thread t3 = new Thread(() -> account1.transfer(account2, 10000));

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();

        System.out.println("Баланс счета 1: " + account1.getBalance());
        System.out.println("Баланс счета 2: " + account2.getBalance());
        System.out.println("Общий баланс: " + (account1.getBalance() + account2.getBalance()));
    }
}
