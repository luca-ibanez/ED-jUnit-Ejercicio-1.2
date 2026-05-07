package ed_ev3_junit_GeneradorIp;

import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;

class GeneradorIpTest {
	
	GeneradorIp generador = new GeneradorIp();

	@RepeatedTest(1000)
	void testGenerarNumero() {
		System.out.println(generador.generarNumero(0, 254));
	}

	@Test
	void testGenerarIp() {
		System.out.println(generador.generarIp());
	}

}
