import java.util.Scanner;
import java.util.StringTokenizer;
//Pham Thi Ngoc My
public class CountString {
       public static void main(String[] args) {
              try (Scanner input = new Scanner(System.in)) {
                    System.out.println("Nhap vao 1 xau ky tu: ");
                    String str = input.nextLine();
                    StringTokenizer strToken = new StringTokenizer(str, " ");
                    System.out.println("So cac tu trong xau la: " + strToken.countTokens());
                }
       }
}
