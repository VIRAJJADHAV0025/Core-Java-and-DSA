public class ReverseNumber {
public static void main(String [] args) {
int revNum = 0;
int n = 7789;
System.out.println("Actual Number : " + n);
while(n>0) {
int   lastDigit = n % 10;
revNum = (revNum * 10) + lastDigit;
n = n / 10;
}
System.out.println("Reverse Number : " + revNum);
}
}
