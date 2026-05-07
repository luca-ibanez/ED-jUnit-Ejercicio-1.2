package ed_ev3_junit_GeneradorIp;

import java.util.Random;

public class GeneradorIp {
	
	Random rnd = new Random();

	public int generarNumero(int min, int max) {
		return rnd.nextInt(min, max + 1);
	}
	
	public String generarIp() {
		return generarNumero(1, 255) + "." + generarNumero(0, 255) + "." + generarNumero(0, 255) + "." + generarNumero(1, 255);
	}
}
