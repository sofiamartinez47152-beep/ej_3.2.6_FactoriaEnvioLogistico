public class RetiroSucursal implements ServicioEnvio {
    @Override
    public String calcularCostoYPlazo(double pesoKg, double distanciaKm) {
        double costo = 0.0; //Gratis por retiro en local
        return "Retiro en Sucursal | Costo: $0.0 (Sin costo de envío) | Plazo estimado: Disponible en 2 horas.";
    }
}