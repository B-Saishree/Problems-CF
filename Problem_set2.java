// PROBLEM SET 2

//problem 1 
import java.util.Scanner;

class Codechef
{
	public static void main (String[] args) 
	{
	 Scanner scanner = new Scanner(System.in);
        int x = scanner.nextInt();
        int y = scanner.nextInt();
        for(int i = 1; i <= y; i++){
            System.out.println(x);
        }
        
	}
}

//problem 2
import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int x = scanner.nextInt();
        for(int i = 1; i <= 1000 ; i++){
            if(i*x <= 1000){
                System.out.println(i*x);
            }
    
        }
    }
}

//problem 3 
import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String firstName = scanner.nextLine();
        String secondName = scanner.nextLine();
        int x = scanner.nextInt();
        for(int i = 1; i <= x ; i++){
                System.out.println(firstName+secondName);
            }

    }
}