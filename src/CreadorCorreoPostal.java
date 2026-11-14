public class CreadorCorreoPostal extends CreadorEnvio {
    @Override
    public ServicioEnvio crearServicio(){
        return new EnvioCorreoPostal();
    }
    @Override
    public boolean validarDestino(String zonaDestino){
        return true; //El correo postal llega a todo el país
    }
}