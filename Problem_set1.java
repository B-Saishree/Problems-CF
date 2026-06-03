//PROBLEM SET 1

//Problem 1
import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num = scanner.nextInt();
        String str = scanner.nextLine();
        char ch = scanner.next().charAt(0);
        System.out.println(num);
        System.out.println(str);
        System.out.println(ch);
        
        
        
    }
}

//Problem 2
import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int c = scanner.nextInt();
        if(a+b+c==180){
            System.out.println("Triangle is formed");
        }
        else{
            System.out.println("Triangle is not formed");
        }
        
    }
}

//Problem 3
import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int mark = scanner.nextInt();
        if(mark>=90){
            System.out.println("Grade A");
        }
        else if(mark>=80){
            System.out.println("Grade B");
        }
        else if(mark>=60){
            System.out.println("Grade C");
        }
        else if(mark>=35){
            System.out.println("Grade D");
        }
        else{
            System.out.println("Fail");
        }
        
    }
}

//Problem 4
import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int size = scanner.nextInt();
        switch(size){
            case 29:
                System.out.println("small");
                break;
            case 30:
                System.out.println("Medium");
                break;
            case 38:
                System.out.println("Large");
                break;
            case 42:
                System.out.println("XLarge");
                break;
            default:
                System.out.println("Invalid");
                
        }
    }
}

