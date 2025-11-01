package ex002;
import java.util.Scanner;
public class Ex2 {
	public class Ex2_PadraoCrescente {
	    
	    public static void imprimePadrao(int n) {
	        for (int i = 1; i <= n; i++) {
	            for (int j = 1; j <= i; j++) {
	                System.out.print(j + " ");
	            }
	            System.out.println();
	        }
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Digite o valor de n: ");
	        int n = sc.nextInt();
	        imprimePadrao(n);
	        sc.close();
	    }
	}