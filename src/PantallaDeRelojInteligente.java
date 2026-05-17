public class PantallaDeRelojInteligente implements  Pantalla{
    @Override
    public void mostrarEnPantalla(float numero) {
        System.out.println("Reloj Inteligente: " + numero + " °C");
    }
}
