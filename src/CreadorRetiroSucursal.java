public class CreadorRetiroSucursal extends CreadorEnvio {
    @Override
    public ServicioEnvio crearServicio(){
        return new RetiroSucursal();
    }
    @Override
    public boolean validarDestino(String zonaDestino){
        return zonaDestino.equalsIgnoreCase("Local") || zonaDestino.equalsIgnoreCase("Capital");
    }
}