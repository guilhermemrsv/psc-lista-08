package ex4;

import java.util.Scanner;
public class Ex4 {
	 public static char verificaNumero(int num) {
	        if (num > 0)
	            return 'P';
	        else
	            return 'N';
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Digite um número: ");
	        int n = sc.nextInt();

	        System.out.println("Resultado: " + verificaNumero(n));
	        sc.close();
	    }
	}