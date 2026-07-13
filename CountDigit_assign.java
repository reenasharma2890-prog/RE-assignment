package weeklyassign;

public class CountDigit_assign {
	public static void main(String[] args) {
		//TODO Auto - generated method stub
		int num= 987654;
		int count = 0;
		
		//num%10=5  //last digit
		//num=num/10=987654
		
		for(;num>0;)
		{
			count++;//6
			num=num/10;//9
		}
		System.out.println("Number of Digits;"+count);
	}

}
