import java.util.Scanner;
//Pham Thi Ngoc My
public class IO {
	 public static void main(String[] args) {
	        System.out.println("Vui long nhap a:");
	        
	        Scanner sr= new Scanner(System.in);
	        int a= sr.nextInt();
	        
	        System.out.println("Gia tri cua a:" + a);
	        
	        System.out.println("Vui long nhap b:");
	        
	        Scanner sr2= new Scanner(System.in);
	        int b= sr2.nextInt();
	        
	        System.out.println("Gia tri cua b:" + a);
	        System.out.println("Tong so a va b:" + (a+b));
	    }
}
