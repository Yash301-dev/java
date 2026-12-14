import java.util.Scanner;

class M2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Plece Enter the 1.0(Prime ):");
		System.out.println("Plece Enter the 2.0(Reverce):");
		System.out.println("Plece Enter the 3.0(Factorial):");
		System.out.println("Plece Enter the 4.0(PowerNum):");
		System.out.println("Plece Enter the 5.0(SumOfDigit):");
		System.out.println("Plece Enter the 6.0(palindrome num)");
		System.out.println("Plece Enter the 7.0(Spy number)");
		System.out.println("Plece Enter the 8.0(Neon number)");
		System.out.println("Plece Enter the 9.0(Pefect number)");
		System.out.println("Plece Enter the 10.0(Count of the Prime numbers)");
		System.out.println("Plece Enter the 11.0(Sum of prime Number)");
		System.out.println("Place Enter the 12.0(Chake the accurance of the digit :)");
		System.out.println("Plese Enter the 13.0(Amstong number) ");	
		System.out.println("Plese Enter the 14.0(Automorfic number) ");
		
		
		System.out.println("Enter the name of the number program From the list");
        String name = sc.nextLine();

        switch (name){
            case "prime", "prime number", "prime num": {
                System.out.println("Enter the Prime number:");
                int num = sc.nextInt();
                PrimeNum(num);
                break;
            }
            case "reverse number", "reverse": {
                System.out.println("Enter the Reverce number:");
                int num = sc.nextInt();
                ReverseNum(num);
                break;
            }
			case "Power","power number":
			{
				System.out.println("Enter the Base");
				int base=sc.nextInt();
				System.out.println("Enter the raise");
				int raise=sc.nextInt();
				PowerNum(base,raise);
				break;
			}
            case "factorial", "factorial num", "fact num": {
                System.out.println("Enter the factorial number:");
                int num = sc.nextInt();
                FactNum(num);
                break;
            }
			case "palindrome"," palindrome num":{
				System.out.println("Enter the palindrome number");
				int num=sc.nextInt();
				palindromeNum(num);
				break;
			}
			case "Spy number","Spy":
			{
				System.out.println("Enter the Spy nubmer");
				int num=sc.nextInt();
				SpyNum(num);
				break;
			}
			case "Neon number", "Neon":
			{
		         System.out.println("Enter the Neon nubmer");
				 int num= sc.nextInt();
				 NeonNum(num);
				 break;
			}
			case "PerfectNumber","Perfect":
			{
				System.out.println("Enter the Perfect number ");
				int num =sc.nextInt();
				PerfectNum(num);
				break;
			}
			case "CountPrime","CtPrime":
			{
				System.out.println("Enter the Count Of prime ");
				int num = sc.nextInt();
				CountPrime(num);
				break;
			}
			case "SumPrime","SumOfPrime","sumprime":
			{
				System.out.println("Enter the Number");
				int num=sc.nextInt();
				SumPrime(num);
				break;
			}
			case "AccaranceNum","AccOFNum":
			{
				System.out.println("Enter the number");
				int  num = sc.nextInt();
				AccarnceNum(num);
				break;
			}
			case "Amstrong number", "Amstrong":
			{
				System.out.println("Enter the number");
				int num= sc.nextInt();
				AmstrongNum(num);
				break;
			}
			case "AutomorficNumber","AutomorficNum":
			{
				System.out.println("Enter the number");
				int num= sc.nextInt();
				AutomorficNum(num);
				break;
			}
            default: {
                System.out.println("Plese enter the Valid number");
            }
        }
    }

    public static void PrimeNum(int num) {
        if (num <= 1) {
            System.out.println("It is not a prime number");
            return;
        }
        int den = 2;
        while (den < num) {
            if (num % den == 0) {
                break;
            }
            den++;
        }
        if (num == den) {
            System.out.println("It is a prime number");
        } else {
            System.out.println("It is not a prime number");
        }
    }

    public static void ReverseNum(int temp) {
        int rev = 0;
        while (temp != 0) {
            rev = rev * 10 + (temp % 10);
            temp /= 10;
        }
        System.out.println(rev);
    }

    public static void FactNum(int num) {
        int fact = 1;
        while (num > 0) {
            fact *= num;
            num--;
        }
        System.out.println(fact);
    }
	public static void PowerNum(int base , int raise)
	{
		int pow=1;
		while (raise>0)
		{
			pow*=base;
			raise--;
		}
		System.out.println(pow);
	}
	public static void palindromeNum(int num)
	{
		int rev=0;
		int temp=num;
		
		while (temp!=0)
		{
		   rev = rev * 10 +temp%10;
			temp/=10;
			 
		}
		if (num==rev)
		{
			System.out.println("It is palindrome number : "+rev);
		}
		else{
			System.out.println("not palindrome");
		}
				
	}
	   public static void SpyNum(int num)
	{
		int sum =0;
		int pro=1;
		int temp=num;
		while (temp>0)
		{
			sum=sum+(temp%10);
			pro=pro*(temp%10);
			temp/=10;
		}
		if (pro==sum)
		{
			System.out.println("It is the Spy number :"+"PRO :"+pro+ ":Sum: "+sum);
		}
		else{
			System.out.println("It is not Spy nubmer :");
		}
	}
	public static void NeonNum(int num)
	{
		int temp=num;
		int sq=0;
		int sum=0;
		while (temp>0)
		{
			 sq=num*num;
			 sum=sum+sq;
			
			
		}
		if (sq==sum)
		{
			System.out.println("It is a neon number : " +sum+ " :" +sq);
		}
		else
		{
			System.out.println("it not neon number");
		}
	}
	public static void PerfectNum(int num)
	{
		int sum=0;
		int den=0;
		for (den = 1;den<num ;den++)
		{
			if (num%den==0)
			{
				sum+=den;
			}
		}
		System.out.println(den);
		if (num==sum)
		{
			System.out.println(sum+" :Perfect number");
		}
		else 
		{
			System.out.println("It is not Perfect number");
		}
	}
	public static void CountPrime(int num)//153
	{
		int ct =0;
		while (num>0)
		{
			int last=num%10;
			if (last==2||last==3||last==5||last==7)
			{
				ct++;
			}
			num/=10;
		}
		System.out.println("The Count is : "+ct);
	}
	public static void SumPrime(int num)
	{
		int sum =0;
		while (num>0)
		{
			int last = num%10;
			if (last==2||last==3||last==5||last==7)
			{
				sum=sum+last;
			}
			num/=10;
		}
		System.out.println("The sum of Prime digit is : "+sum);
	}
	public static void AccarnceNum(int num)
	{
		int  digit =1;
		int acc=0;
		while (num>0)
		{
			int last = num%10;
			if (digit==last)
			{
				acc++;
			}
			num/=10;
		}
		System.out.println("The acc of the number is  :"+acc);
	}

	
	public static void AmstrongNum(int num)//153
	{
		int ct=0;
		for (int i=num;i!=0 ;i/=10 )//3
		{
			ct++;//3
		}
		int sum=0;
 
		for (int i=num;i!=0 ;i/=10 )//2
		{
			int pow=1;
			int last=i%10;//5
 
			for (int j=0;j<ct ;j++ )//0<3,
			{
				pow*=last;//125
				          
			}
			sum=sum+pow; 
		}
					System.out.println(sum+" = "+num);
 
		if (sum==num)
		{
			System.out.println("it is Amstrong number");
		}
		else {
			System.out.println(sum+"It is not an Amstrong number");
		}
		
	}
	public static void AutomorficNum(int num)//5*5=25
	{
		int ct =0;
		
		for (int i=num;i!=0 ;i/=10 )
		{
			ct++;
		}
		int sq=num*num;//25
		int div=1;
		for (int i=0;i<ct ;i++ )//1
		{
			  div=div*10; 
		}
		int last = sq%div;
		if (last==num)
		{
			System.out.println("Automorfic number");
		}
		else{
			System.out.println("not Automorfic number ");
		}
	}
	

} 
