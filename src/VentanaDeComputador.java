public class VentanaDeComputador implements Pantalla{
    @Override
    public void mostrarEnPantalla(float numero) {
        System.out.println("Ventana de computador: " + numero + " °C");
    }
}
