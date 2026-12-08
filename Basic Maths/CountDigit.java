public class CountDigit {
public static void main(String [] args) {
int countDigits = 0;
int lastDigit = 0;
int n = 7789;
while(n>0) {
lastDigit = n % 10;
countDigits++;
System.out.print(lastDigit + " ");
n = n / 10;
}
System.out.println("\nTotal Digits : " + countDigits);
}
}
