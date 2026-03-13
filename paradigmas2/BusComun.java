package paradigmas2;


import java.util.ArrayList;

public class BusComun {
    private ArrayList<Usuario> nodos = new ArrayList<>();
    public boolean hayActividad = false;

    public void conectarNodo(Usuario u) { nodos.add(u); }

    public void enviarTransmision(Mensaje m) {
        hayActividad = true; // Activa el brillo del cable en la ventana principal
        for (Usuario u : nodos) {
            u.recibir(m);
        }
    }
}