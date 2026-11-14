public class EnvioCorreoPostal implements ServicioEnvio {
    @Override
    public String calcularCostoYPlazo(double pesoKg, double distanciaKm){
        double costo = 500 + (pesoKg * 100) + (distanciaKm * 5);
        return "Correo Postal | Costo: $" +costo+ " | Plazo estimado: 5 a 7 días hábiles.";
    }
}