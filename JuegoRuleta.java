package ruleta;
import java.util.Scanner;
public class JuegoRuleta {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Ruleta rule = new Ruleta();
		do {
			System.out.println("¿A que quieres apostar?");
			System.out.println("1. Color");
			System.out.println("2. Fila");
			System.out.println("3. Docena");
			System.out.println("4. Numero");
			System.out.println("5. Par/impar");
			int juego = sc.nextInt();
		
			switch(juego) {
				case 1 -> {
					System.out.println("¿Cuanto quieres apostar?");
					int apuesta = sc.nextInt();
					System.out.println("¿A que color?");
					System.out.println("1. Negro");
					System.out.println("2. Rojo");
					System.out.println("3. Verde");
					int colorApostado = sc.nextInt();
					
					boolean color = rule.apuestaColor(apuesta, colorApostado);
					
					System.out.println("Tu saldo actual es de: " + rule.saldo);
					System.out.println();
				}
				case 2 -> {
					System.out.println("¿Cuanto quieres apostar?");
					int apuesta = sc.nextInt();
					System.out.println("¿A qué fila quieres apostar?");
					System.out.println("1. Fila uno");
					System.out.println("2. Fila dos");
					System.out.println("3. Fila tres");
					int filaApostada = sc.nextInt();
					
					boolean fila = rule.apuestaFila(apuesta, filaApostada);
				
					System.out.println("Tu saldo actual es de: " + rule.saldo);
					System.out.println();
				}
				case 3 -> {
					System.out.println("¿Cuanto quieres apostar?");
					int apuesta = sc.nextInt();
					
					System.out.println("¿A qué docena quieres apostar?");
					System.out.println("1. Primera docena");
					System.out.println("2. Segunda docena");
					System.out.println("2. Tercera docena");
					int docenaApostada = sc.nextInt();
					
					boolean docena = rule.apostarDocena(apuesta, docenaApostada);
					
					System.out.println("Tu saldo actual es de: " + rule.saldo);
					System.out.println();
					
				}
				case 4 -> {
					System.out.println("¿Cuanto quieres apostar?");
					int apuesta = sc.nextInt();
					System.out.println("Elige un número");
					int numeroApostado = sc.nextInt(); 
					
					boolean numero = rule.apostarNumero(apuesta, numeroApostado);
					
					System.out.println("Tu saldo actual es de: " + rule.saldo);
					System.out.println();
				}
				case 5 -> {
					System.out.println("¿Cuanto quieres apostar?");
					int apuesta = sc.nextInt();
					
					System.out.println("¿Quieres apostar a par o impar?");
					System.out.println("1. Par");
					System.out.println("2. Impar");
					int paridadApostada = sc.nextInt();
					
					boolean paridad = rule.apostarParidad(apuesta, paridadApostada);
					
					System.out.println("Tu saldo actual es de: " + rule.saldo);
					System.out.println();
				}
			} 
		} while(rule.saldo > 0);
		if (rule.saldo == 0) System.out.println("Has perdido :(");
	} 
}

