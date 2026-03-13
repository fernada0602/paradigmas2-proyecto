
package paradigmas2;
public class Mensaje {
    private String origen, destino, contenido;
    public Mensaje(String o, String d, String c) {
        this.origen = o; this.destino = d; this.contenido = c;
    }
    public String getDestino() { return destino; }
    public String getOrigen() { return origen; }
    public String getContenido() { return contenido; }
}