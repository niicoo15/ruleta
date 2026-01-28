package ruleta;
import java.util.Scanner;
public class Ruleta {
	Scanner sc = new Scanner(System.in);
	int saldo = 100;
	final int MULTIPLICADOR_NUMERO = 36;
	final int MULTIPLICADOR_COLOR = 2;
	final String ROJO = "rojo";
	final String NEGRO = "negro";
	final String VERDE = "verde";
	final String[] COLORES = {VERDE,ROJO,NEGRO,ROJO,NEGRO,ROJO,NEGRO,ROJO,NEGRO,ROJO,NEGRO,NEGRO,ROJO,NEGRO,ROJO,NEGRO
			,ROJO,NEGRO,ROJO,ROJO,NEGRO,ROJO,NEGRO,ROJO,NEGRO,ROJO,NEGRO,ROJO,NEGRO,NEGRO,ROJO,NEGRO,ROJO,NEGRO,ROJO,NEGRO,ROJO};
	
	int numero() {
		int bolita = (int) (Math.random() *37 );
		return bolita;
	}
	
	boolean apuestaColor(int apuesta, int colorApostado) {
		if(!this.validarApuesta(apuesta)) return false;
		this.saldo = this.saldo - apuesta;
		int bolita = numero();
		String colorBolita = COLORES[bolita];
		
		switch(colorApostado) {
			case 1 -> {
				
				if (colorBolita.equals(ROJO)) {
					this.saldo = this.saldo + apuesta * MULTIPLICADOR_COLOR;
				}
			}
			case 2 -> {
				
				if (colorBolita.equals(NEGRO)) {
					this.saldo = this.saldo + apuesta * MULTIPLICADOR_COLOR;
				}
			}
			case 3 -> {
				
				if (colorBolita.equals(VERDE)) {
					this.saldo = this.saldo + apuesta * MULTIPLICADOR_NUMERO;
				}
			}
		}
		return false;
	}
	boolean apuestaFila(int apuesta, int filaApostada) {
		if(!this.validarApuesta(apuesta)) return false;
		this.saldo = this.saldo - apuesta;
		int bolita = numero();
		
		switch(filaApostada) {
		
			case 1 -> {
				int j = 1;
				for (int i = 1; i <= 36; i++) {
					j = j + 3;
					if (j == bolita){
						this.saldo = this.saldo + (apuesta * 3);
					} 
				}			
			}
			case 2 -> {
				int j = 2;
				for (int i = 1; i <= 36; i++) {
					j = j + 3;
					if (j == bolita){
						this.saldo = this.saldo + (apuesta * 3);
					} 
				}			
			}
			case 3 -> {
				int j = 3;
				for (int i = 1; i <= 36; i++) {
					j = j + 3;
					if (j == bolita){
						this.saldo = this.saldo + (apuesta * 3);
					} 
				}
			}
		}
			
		return false;
	}
	
	boolean apostarDocena(int apuesta, int docenaApostada) {
		if(!this.validarApuesta(apuesta)) return false;
		this.saldo = this.saldo - apuesta;
		int bolita = numero();
		
		switch(docenaApostada) {
		
			case 1 -> {
				if (bolita <= 12) {
					this.saldo = (this.saldo + apuesta) * 3;
				}
			}
			case 2 -> {
				if (bolita <= 24 && bolita > 12) {
					saldo = (saldo + apuesta) * 3;
				}
			}
			case 3 -> {
				if (bolita <= 36 && bolita > 24) {
					saldo = (saldo + apuesta) * 3;
				}
			}	
		}		
		return false;
	}
	
	boolean apostarNumero(int apuesta, int numeroApostado) {
		if(!this.validarApuesta(apuesta)) return false;
		this.saldo = this.saldo - apuesta;
		int bolita = numero();
			if (numeroApostado == bolita) {				
				this.saldo = this.saldo + apuesta * MULTIPLICADOR_NUMERO;
			}	
		return false;
	}
	
	boolean apostarParidad(int apuesta, int paridadApostada) {
		if(!this.validarApuesta(apuesta)) return false;
		this.saldo = this.saldo - apuesta;
		int bolita = numero();
		
		switch(paridadApostada) {
			case 1 -> {
				if (bolita % 2 == 0) {
					this.saldo = (this.saldo + apuesta) * 2;
				}
			}
			
			case 2 -> {
				if (bolita % 2 != 0) {
					this.saldo = (this.saldo + apuesta) * 2;
				}
			}
		}
			return false;
	}
	boolean validarApuesta(int apuesta) {
		if (apuesta <= 0 || apuesta > this.saldo ){
			return false;
		} else return true;
	}
}

