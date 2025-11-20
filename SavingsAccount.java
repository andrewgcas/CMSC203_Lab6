
public class SavingsAccount extends BankAccount{
	private double rate = 0.025;
	private int savingsNumber = 0;
	private String accountNumber;
	
	public SavingsAccount(String name, double balance) {
		super(name,balance);
		
		accountNumber = super.getAccountNumber()+"-"+savingsNumber;
	}
	public SavingsAccount(SavingsAccount otherSaving,double balance) {
		super(otherSaving,balance);
		savingsNumber++;
		this.accountNumber = super.getAccountNumber()+"-"+savingsNumber;
		
	}
	public void postInterest() {
		double monthRate = rate/12.0;
		double interest = super.getBalance() *monthRate;
		super.deposit(interest);
	}
	
	@Override
	public String getAccountNumber() {
		return accountNumber;
	}
	
}
