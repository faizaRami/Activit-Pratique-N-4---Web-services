package ws;

import java.util.Date;

public class BankAccount {
    private int accountId;
    private double balance;
    private Date createAt;
    public BankAccount() {

    }

    public BankAccount(int accountId, double balance, Date createAt) {
        this.accountId = accountId;
        this.balance = balance;
        this.createAt = createAt;
    }

    public int getAccountId() {
        return accountId;
    }

    public void setAccountId(int accountId) {
        this.accountId = accountId;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public Date getCreateAt() {
        return createAt;
    }

    public void setCreateAt(Date createAt) {
        this.createAt = createAt;
    }



}
