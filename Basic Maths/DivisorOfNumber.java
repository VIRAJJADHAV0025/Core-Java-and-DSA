import java.util.*;
public class DivisorOfNumber {
public static void main(String [] args) {
Scanner sc = new Scanner(System.in);
int count = 0;
System.out.print("Enter a number : ");
int n = sc.nextInt();
ArrayList<Integer> ls = new ArrayList<>();
for(int i=1;i * i<=n;i++) {
if(n % i == 0) {
count++;
ls.add(i);

if(n/i != i) {
count++;
ls.add(n/i);
}
}
}
Collections.sort(ls);
for(int i : ls) {
System.out.print(i + " ");
}
System.out.println("Count of Divisors of number " + n + " are " + count);
}
}
