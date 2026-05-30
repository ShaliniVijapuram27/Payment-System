package Payment;
public class NetBankingPayment extends Pay{
	@Override
	public void pay(double amount) {
		System.out.println("Card Payment Suscessfully");
		System.out.println("Amount Paid: "+amount);
	}
}