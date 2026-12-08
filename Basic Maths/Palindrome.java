import java.util.Scanner;
public class Palindrome {
public static void main(String [] args) {
Scanner input = new Scanner(System.in);
int revNum = 0;
System.out.print("Enter a number : ");
int n = input.nextInt();
int copyofn = n;
System.out.println("Actual Number : " + copyofn);
while(n>0) {
int   lastDigit = n % 10;
revNum = (revNum * 10) + lastDigit;
n = n / 10;
}
System.out.println("Reverse Number : " + revNum);
if(copyofn == revNum) {
System.out.println("The number is palindrome.");
}else {
System.out.println("The number is not palindrome.");
}
}
}
