import java.util.*;
public class PrimeNumber {
public static void main(String [] args) {
Scanner sc = new Scanner(System.in);
int count = 0;
System.out.print("Enter a number : ");
int n = sc.nextInt();
if(n == 1) {
System.out.print("The number is a prime number.");
return;
}
for(int i=1; i * i<=n;i++) {
if(n % i == 0) {
count++;

if(n/i != i) {
count++;
}
}
}
if(count == 2) {
System.out.print("The number is a prime number.");
}else {
System.out.print("The number is not a prime number.");
}
}
}
