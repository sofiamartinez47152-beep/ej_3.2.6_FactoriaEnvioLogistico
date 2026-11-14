public abstract class CreadorEnvio {
    public abstract ServicioEnvio crearServicio(); //Metodo fábrica: Las subclases deciden el transportista
    public abstract boolean validarDestino(String zonaDestino); //Valida requisitos geográficos
    //Lógica de negocio central que valida y procesa el envío
    public void procesarLogistica(String zonaDestino, double pesoKg, double distanciaKm){
        System.out.println("Validando zona de destino y restricciones geográficas...");
        //La factoría valida que los datos de destino cumplan con los requisitos
        if(!validarDestino(zonaDestino)){
            System.out.println("Envío rechazado: El transportista seleccionado no opera en la zona '" +zonaDestino+ "'.");
            return;
        }
        ServicioEnvio servicio = crearServicio(); //Pide el servicio a la fábrica correspondiente
        String resultado = servicio.calcularCostoYPlazo(pesoKg, distanciaKm); //Calcula costo y plazo
        System.out.println("- " + resultado);
    }
}