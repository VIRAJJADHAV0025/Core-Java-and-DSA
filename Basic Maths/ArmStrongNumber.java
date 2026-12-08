import java.util.Scanner;
public class ArmStrongNumber {
public static void main(String [] args) {
Scanner input = new Scanner(System.in);
System.out.print("Enter a number : ");
int n = input.nextInt();
int dup = n;
int sum = 0;
while(n>0) {
int lastdigit = n % 10;
sum = sum + (lastdigit * lastdigit * lastdigit);
n = n / 10;
}
if(dup == sum) {
System.out.println("The number is ArmStrong Number.");
}else {
System.out.println("The number is not a ArmStrong Number.");
}
}
}
