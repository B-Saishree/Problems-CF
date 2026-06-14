
//WEEK 2

// PATTERN 6

import java.util.Scanner;


class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner scanner = new Scanner(System.in);
        int N = scanner.nextInt();
        for(int i=1;i<=N;i++){
            for(int j=1;j<=N-i+1;j++){
                System.out.print("*");
            }
            System.out.println();
        }
	}
}

//PATTERN 7 
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        for(int i = n; i >= 1; i--) {
            for(int j = i; j >= 1; j--) {
                System.out.print(j);
            }
            System.out.println();
        }

        scanner.close();
    }
}

//PATTERN 8

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
        System.out.println();
        }
    }
}

//PATTERN 11
import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i-1;j++){
                System.out.print(" ");
            }
            for(int j=1;j<=2*n-(2*i-1);j++){
                System.out.print("*");
            }
        System.out.println();
        }
    }
}

//PATTERN 14
import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(i+" ");
            }
        System.out.println();
        }
    }
}

//Count digits in a number
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int count=0;
        while(n>0){
            count = count+1;
            n=n/10;
        }
        System.out.println(count);
    }
}