package bankAccount;
import java.math.BigDecimal;

// public class Account: It is the statement in java which defines the class
// Access modifier is "public", which makes this class visible inside and outside the package "bankAccount"
public class Account {
	
	// instance fields
	private long accountNumber;
	private double accountBalance;
	private String customerName;
	private String email;
	private String phoneNumber;
	
	public long getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(long accountNumber) {
		this.accountNumber = accountNumber;
	}
	public double getAccountBalance() {
		return accountBalance;
	}
	public void setAccountBalance(double accountBalance) {
		this.accountBalance = accountBalance;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPhoneNumber() {
		return phoneNumber;
	}
	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	
	public void depositFunds(double amount) {
		if(amount >= 0.0) {
			this.accountBalance += amount;
		}
	}
	
	public void withdrawAmount(double amount) {
		if(this.accountBalance >= amount) {
			this.accountBalance -= amount;
		}else {
			System.out.println("Operation not allowed !!");
		}
	}
	

}
