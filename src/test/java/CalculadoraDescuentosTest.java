import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.beans.Transient;

public class CalculadoraDescuentosTest {

    @Test
    void aplicarDescuentoFijo() {
      CalculadoraDescuentos calc = new CalculadoraDescuentos();
      double resultado = calc.aplicarDescuentoFijo(100.0, 5.0);
      assertEquals(95.0, resultado, 0.001);
    }

    @Test
    void aplicarDescuentoFijoRetornaCero() {
        CalculadoraDescuentos calc = new CalculadoraDescuentos();
        double resultado = calc.aplicarDescuentoFijo(10.0, 20.0);
        assertEquals(0.0, resultado, 0.001);
    }

}