import java.util.Scanner;

public class ASCIInum {

	public static void main(String[] args) {
		
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		
		if(n>=65 && n<=95)
		{
			System.out.println("uppercase");
		}
		else if(n>=97 && n<=122)
		{
			System.out.println("lowerercase");
		}
		else if(n>=48 && n<=57)
		{
			System.out.println("numeric");
		}
	}

}