import java.util.*;


class Main{
public static void main(String[]args){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the size of the array");
    int a =sc.nextInt(); 
    System.out.println("Enter the elements of the array");
    String arr[]=new String[a];
  for(int i =0;i<a;i++){
    arr[i]=sc.next();
  }
sc.close();
    System.out.println("Arrays to String elements"+Arrays.toString(arr));
    System.out.println("Arrays elements");
    for (int i = 0; i < a; i++) {
      System.out.print(arr[i] + " ");
    }
    System.out.println();

}}