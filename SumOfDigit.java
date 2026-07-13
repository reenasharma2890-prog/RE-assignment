package weeklyassign;

public class SumOfDigit {

	public static void main(String[] args) {
		int num = 4567;
		int sum=0;
		for(;num>0;)
		{
			int lastDigit=num%10;//7+6+5
			sum=sum+lastDigit;
			num=num/10;//456
		}
		System.out.println("Sum:"+sum);
	}

}
