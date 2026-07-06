package model;

public class User extends Person {

    private long id;
    private String mobileNumber;
    private String pin;
    private double balance;

    public User() {
    }

    public User(long id,
                String mobileNumber,
                String pin,
                String fullName,
                double balance) {

        super(fullName);

        this.id = id;
        this.mobileNumber = mobileNumber;
        this.pin = pin;
        this.balance = balance;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getPin() {
        return pin;
    }

    public void setPin(String pin) {
        this.pin = pin;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}