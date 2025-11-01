package ex003;
import java.util.Scanner;
public class Ex3 {
	 public static int soma(int a, int b, int c) {
	        return a + b + c;
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Digite o primeiro número: ");
	        int x = sc.nextInt();
	        System.out.print("Digite o segundo número: ");
	        int y = sc.nextInt();
	        System.out.print("Digite o terceiro número: ");
	        int z = sc.nextInt();

	        System.out.println("Soma = " + soma(x, y, z));
	        sc.close();
	    }
	}