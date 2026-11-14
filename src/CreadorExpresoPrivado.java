public class CreadorExpresoPrivado extends CreadorEnvio {
    @Override
    public ServicioEnvio crearServicio() {
        return new EnvioExpresoPrivado();
    }
    @Override
    public boolean validarDestino(String zonaDestino){
        //Supongamos que el expreso solo opera en zonas urbanas principales
        return zonaDestino.equalsIgnoreCase("Urbana") || zonaDestino.equalsIgnoreCase("Capital");
    }
}