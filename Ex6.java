package ex6;
import java.util.Scanner;
public class Ex6 {
	 public static String converterHora(int hora, int minuto) {
	        String periodo;
	        int hora12;

	        if (hora == 0) {
	            hora12 = 12;
	            periodo = "A";
	        } else if (hora == 12) {
	            hora12 = 12;
	            periodo = "P";
	        } else if (hora > 12) {
	            hora12 = hora - 12;
	            periodo = "P";
	        } else {
	            hora12 = hora;
	            periodo = "A";
	        }

	        return String.format("%d:%02d %s.M.", hora12, minuto, periodo);
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        char continuar;

	        do {
	            System.out.print("Digite a hora (0–23): ");
	            int hora = sc.nextInt();
	            System.out.print("Digite os minutos (0–59): ");
	            int minuto = sc.nextInt();

	            System.out.println("Formato 12h: " + converterHora(hora, minuto));

	            System.out.print("Deseja converter outro horário? (s/n): ");
	            continuar = sc.next().toLowerCase().charAt(0);
	        } while (continuar == 's');

	        System.out.println("Programa encerrado.");
	        sc.close();
	    }
	}