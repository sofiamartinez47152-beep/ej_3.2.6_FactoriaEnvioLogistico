public class Main {
    public static void main(String[] args) {
        System.out.println("\nPrueba 1: Correo Postal a zona Rural:");
        CreadorEnvio envio1 = new CreadorCorreoPostal();
        envio1.procesarLogistica("Rural", 5.0, 300.0);

        System.out.println("\nPrueba 2: Expreso Privado a zona Urbana (Válido):");
        CreadorEnvio envio2 = new CreadorExpresoPrivado();
        envio2.procesarLogistica("Urbana", 2.0, 50.0);

        System.out.println("\nPrueba 3: Expreso Privado a zona Rural (Debe rechazar por validación geográfica):");
        envio2.procesarLogistica("Rural", 2.0, 50.0);
    }
}