
public class CheckingAccount extends BankAccount{
	private final static double FEE = 0.15;
	
	public CheckingAccount(String name, double amount) {
		super(name,amount);
		String accountNumber = super.getAccountNumber()+"-10";
		super.setAccountNumber(accountNumber);
	}
	@Override
	public boolean withdraw(double amount) {
		boolean completed = true;
		
		if(amount <= getBalance()) {
			double balance = getBalance()-(amount+FEE);
			setBalance(balance);
		}else {
			completed = false;
		}
		return completed;
	}
	
	
}
