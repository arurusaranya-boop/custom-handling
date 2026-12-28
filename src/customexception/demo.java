package customexception;
class InsufficentBalanceException extends Exception{
	InsufficentBalanceException(String message){
		super(message);
	}
	
}
public class demo {
	static void withdraw(int balance, int amount) throws InsufficentBalanceException{
		if(amount>balance) {
			throw new InsufficentBalanceException(
					"insufficent balance");
				
		}
		System.out.println("withdraw complete");
	}
	public static void main(String[] args) {
		int balance=10000;
		try {
			withdraw(balance,5000);
		}
		catch(InsufficentBalanceException e) {
			System.out.println(e.getMessage());
		}
	}

}
