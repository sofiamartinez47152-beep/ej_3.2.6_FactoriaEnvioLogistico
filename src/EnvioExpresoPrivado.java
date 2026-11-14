public class EnvioExpresoPrivado implements ServicioEnvio {
    @Override
    public String calcularCostoYPlazo(double pesoKg, double distanciaKm){
        double costo = 1500 + (pesoKg * 250) + (distanciaKm * 15);
        return "Expreso Privado | Costo: $" +costo+ " | Plazo estimado: 24 a 48 horas.";
    }
}