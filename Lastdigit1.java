import java.io.*;
import java.util.*;
  public class Lastdigit
{
public static void main(String[] args)
{
  int num;
scanner sc =new scanner(system.in);
system.out.println("Enter the number");
num = sc.nextInt();
int n1 = num%10;
system.out.println("Last of digit of "+num+" is "+n1);
}
}