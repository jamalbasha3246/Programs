import java.util.Scanner;
class Minproduct
{
public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
int n = sc.nextInt();
int[] arr = new int[n];
for(int i=0;i<arr.length;i++)
{
arr[i]= sc.nextInt();
}
 int res=Minproductsmall(arr);
System.out.print(res);
}

public static long Minproductsmall(int[] arr)
{
long product =Long.MAX_VALUE;
for(int i=0;i<arr.length-1;i++)
{
for(int j=i+1;j<arr.length;j++)
{
long product = (long)arr[i]*(long)arr[j];
if(product<minproduct)
{
minproduct = product; 
}
}
}
return minproduct;
}



}