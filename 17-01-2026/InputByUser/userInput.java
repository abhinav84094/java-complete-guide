import java.util.Scanner;

class userInput{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        // System.out.print("Enter a Number : ");
        // int num1 = sc.nextInt();
        // System.out.println("You entered number : " + num1+" ok");
        // System.out.print("Enter a Float Number : ");
        // float f1 = sc.nextFloat();
        System.out.print("Enter your name : ");
        String str = sc.nextLine();
        System.out.println( str);
    }
}