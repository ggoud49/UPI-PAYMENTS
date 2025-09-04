import java.util.Scanner;
class UPIPayment
{
	static Scanner sc=new Scanner(System.in);
	long upiId=sc.nextLong();
	String bankName=sc.next();
}
class Gpay extends UPIPayment
{
	void pay()
	{
		System.out.println(super.upiId);
		System.out.println(super.bankName);
		System.out.println("Payment done with Gpay");
	}
}
class Phonepe extends UPIPayment
{
	void pay()
	{
		System.out.println(super.upiId);
		System.out.println(super.bankName);
		System.out.println("Payment done with phonepe");
	}
}
class Cvpay extends UPIPayment
{
	void pay()
	{
		System.out.println(super.upiId);
		System.out.println(super.bankName);
		System.out.println("Payment done with Cvpay");
	}
}
class Test
{
	public static void main(String args[])
	{
		Gpay obj=new Gpay();
		obj.pay();
		Phonepe obj1=new Phonepe();
		obj1.pay();
		Cvpay obj2=new Cvpay();
		obj2.pay();
	}
}

		
	
	