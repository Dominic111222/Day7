package Threads;

import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class BankingApp {

	private int balance;

	public BankingApp(int initialBalance) {
		this.balance = initialBalance;
	}

	public synchronized void deposit(int amount) {
		balance += amount;
		System.out.println(Thread.currentThread().getName() + " Deposited ₹" + amount + " | Balance: ₹" + balance);
	}

	public synchronized void withdraw(int amount) {
		if (balance >= amount) {
			balance -= amount;
			System.out.println(Thread.currentThread().getName() + " Withdrawn ₹" + amount + " | Balance: ₹" + balance);
		} else {
			System.out.println(Thread.currentThread().getName() + " Failed! Insufficient Balance.");
		}
	}

	public synchronized int getBalance() {
		return balance;
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter initial bank balance:");
		int initialBalance = sc.nextInt();

		BankingApp account = new BankingApp(initialBalance);

		ExecutorService executor = Executors.newFixedThreadPool(3);

		while (true) {

			System.out.println("1. Check Balance");
			System.out.println("2. Deposit Money");
			System.out.println("3. Withdraw Money");
			System.out.println("4. Parallel Withdrawals");
			System.out.println("5. Exit");

			System.out.println("Enter youre choice");
			int choice = sc.nextInt();

			switch (choice) {

			case 1:
				System.out.println("Current Balance: " + account.getBalance());
				break;

			case 2:
				System.out.print("Enter amount to deposit: ");
				int dep = sc.nextInt();

				executor.execute(() -> account.deposit(dep));
				break;

			case 3:
				System.out.print("Enter amount to withdraw: ");
				int w = sc.nextInt();

				executor.execute(() -> account.withdraw(w));
				break;

			case 4:
				System.out.println("Simulating parallel withdrawals...");

				executor.execute(() -> account.withdraw(initialBalance / 2));
				executor.execute(() -> account.withdraw(initialBalance / 2));
				break;

			case 5:
				System.out.println("Shutting down...");
				executor.shutdown();
				sc.close();
				return;

			default:
				System.out.println("Invalid choice!");
			}
		}
	}
}