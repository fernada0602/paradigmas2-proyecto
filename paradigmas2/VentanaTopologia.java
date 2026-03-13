package paradigmas2;
import javax.swing.*;
import java.awt.*;

public class VentanaTopologia extends JFrame {
    BusComun busFisico = new BusComun();
    boolean cableBrillando = false;

    public VentanaTopologia() {
        setTitle("Simulador de Topología de Bus - 10 Nodos");
        setSize(800, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JButton btnIniciar = new JButton("Activar Red (10 Nodos)");
        btnIniciar.setBounds(300, 320, 200, 40);
        add(btnIniciar);

        btnIniciar.addActionListener(e -> {
            iniciarRed();
            btnIniciar.setEnabled(false);
        });

        // Hilo para la animación del bus
        new Thread(() -> {
            while(true) {
                if(busFisico.hayActividad) {
                    cableBrillando = true;
                    repaint();
                    try { Thread.sleep(600); } catch(Exception ex){}
                    busFisico.hayActividad = false;
                    cableBrillando = false;
                    repaint();
                }
                try { Thread.sleep(100); } catch(Exception ex){}
            }
        }).start();

        setVisible(true);
    }

    private void iniciarRed() {
        for (int i = 0; i < 10; i++) {
            String ip = "192.168.1." + (i + 1);
            Usuario u = new Usuario(ip, busFisico);
            busFisico.conectarNodo(u);
            
            // Acomodar ventanas en 2 filas de 5
            int fila = i / 5;
            int col = i % 5;
            u.setLocation(20 + (col * 290), 50 + (fila * 340));
            u.setVisible(true);
        }
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Dibujar Bus Central
        g2.setStroke(new BasicStroke(6));
        g2.setColor(cableBrillando ? Color.YELLOW : Color.DARK_GRAY);
        g2.drawLine(50, 200, 750, 200);

        // Dibujar 10 Nodos
        for (int i = 0; i < 10; i++) {
            int x = 80 + (i * 65);
            int yNodo = (i % 2 == 0) ? 140 : 260;
            
            g2.setStroke(new BasicStroke(2));
            g2.setColor(Color.BLUE);
            g2.drawLine(x, 200, x, yNodo); // Cable derivación
            g2.fillRect(x - 15, (i % 2 == 0) ? 110 : 260, 30, 30); // PC
            g2.setColor(Color.BLACK);
            g2.drawString(".1." + (i+1), x - 10, (i % 2 == 0) ? 105 : 305);
        }
        
        if(cableBrillando) {
            g2.setColor(Color.RED);
            g2.drawString("TRANSMITIENDO DATOS...", 330, 185);
        }
    }

    public static void main(String[] args) {
        new VentanaTopologia();
    }
}