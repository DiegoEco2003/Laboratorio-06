public class PantallaLCD implements Pantalla{
    @Override
    public void mostrarEnPantalla(float numero) {
        System.out.println("Pantalla LCD: " + numero + " °C");
    }
}
