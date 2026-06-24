package Bankapp;
import java.util.ArrayList;

public class bankacc {

    private ArrayList<bank> accounts;

    public bankacc() {
        accounts = new ArrayList<>();
    }

    public void addAccount(bank account) {
        accounts.add(account);
    }

    public bank searchAccount(int accountNo)
            throws AccountNotFoundException {

        for(bank account : accounts) {

            if(account.getAccountNumber() == accountNo) {
                return account;
            }
        }

        throw new AccountNotFoundException("Account Not Found");
    }

    public void viewBalance(int accountNo) throws AccountNotFoundException {
        bank account = searchAccount(accountNo);
        System.out.println("Current Balance : Rs." + account.getBalance());
    }

    public void transferAmount(int sender, int receiver, double amount) throws AccountNotFoundException, 
    InsufficientBalanceException {
        bank senderAcc = searchAccount(sender);
        bank receiverAcc = searchAccount(receiver);
        senderAcc.withdraw(amount);
        receiverAcc.deposit(amount);

        Transaction t = new Transaction(sender,receiver,amount);
        t.displayTransaction();
        System.out.println("\nTransfer Successful");
    }

    public void displayAllAccounts() {
        for(bank account : accounts) {
            account.displayDetails();
        }
    }
}
