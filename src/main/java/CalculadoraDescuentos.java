
public class CalculadoraDescuentos {
   public double aplicarDescuentoFijo(double monto, double descuento) {
    
        double resultado = monto - descuento;
        return resultado < 0 ? 0 : resultado;
   }
}