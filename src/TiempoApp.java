public class TiempoApp {
    public static void main(String[] args){

        MonitorTiempo monitor = new MonitorTiempo(25);

        PantallaLCD lcd = new PantallaLCD();
        VentanaDeComputador vc = new VentanaDeComputador();
        PantallaDeRelojInteligente ri = new PantallaDeRelojInteligente();

        monitor.agregarPantalla(lcd);
        monitor.agregarPantalla(vc);
        monitor.agregarPantalla(ri);

        System.out.println("Primer Cambio: ");
        monitor.setTemperatura(18.5f);
        System.out.println();
        System.out.println("Segundo Cambio: ");
        monitor.setTemperatura(21.2f);
        System.out.println();
        monitor.eliminarPantalla(vc);
        System.out.println("Tercer Cambio: ");
        monitor.setTemperatura(38.9f);
    }
}
