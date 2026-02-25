package in.ashokit;

public class Test {

	public static void main(String[] args) 
	{
		/* BillCOllector billCOllector=new BillCOllector(); */
		
		// injecting creditcard obj into BillCOllector(Setter Injection);
		
//		billCOllector.setiPayment(new CredicardPayment() );
		
		/*.................................*/
		
		// injecting creditcard obj into BillCOllector(Cnstructor Injection);
		
		BillCOllector billCOllector=new BillCOllector(new CredicardPayment());
		
		BillCOllector bill=new BillCOllector(new DebitcardPayment());
		
		BillCOllector billC=new BillCOllector(new UpiPayment());
		
		billCOllector.collectpay(1500.00);
			
		bill.collectpay(1800.00);

		billC.collectpay(2000.00);
	}

}
