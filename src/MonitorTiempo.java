import  java.util.ArrayList;
import  java.util.List;

public class MonitorTiempo {
    private float temperatura;
    private List<Pantalla> pantallas;

    public MonitorTiempo(float temperatura){
        this.temperatura=temperatura;
        pantallas = new ArrayList<>();
    }

    public void agregarPantalla(Pantalla p){
        pantallas.add(p);
    }

    public void eliminarPantalla(Pantalla p){
        pantallas.remove(p);
    }

    public void setTemperatura(float temperatura){
        this.temperatura=temperatura;
        mostrarPantallas();
    }

    public void mostrarPantallas(){
        for (Pantalla p: pantallas){
            p.mostrarEnPantalla((temperatura));
        }
    }
}
