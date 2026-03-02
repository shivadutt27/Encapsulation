package bankAccount;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Account account1 = new Account();
		System.out.println("Account balance before: " + account1.getAccountBalance());
		account1.depositFunds(100.0);
		//System.out.println("Account balance is After: " + account1.getAccountBalance());
		account1.withdrawAmount(50.0);
		System.out.println("Account balance is After: " + account1.getAccountBalance());
		
	}

}
