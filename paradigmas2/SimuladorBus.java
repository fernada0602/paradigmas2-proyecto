/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package paradigmas2;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class SimuladorBus extends JFrame {
    // Componentes UI
    JComboBox<String> comboOrigen, comboDestino;
    JTextField tMensaje;
    JTextArea monitorBus;
    JButton btnEnviar;
    
    // Lógica
    boolean cableActivo = false;
    String[] ips = new String[10];

    public SimuladorBus() {
        // Configuración de la ventana principal
        setTitle("Simulador de Red: Topología de Bus (10 Nodos)");
        setSize(900, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(new Color(240, 240, 240));

        // Inicializar IPs
        for (int i = 0; i < 10; i++) ips[i] = "192.168.1." + (i + 1);

        componentesControl();
        setVisible(true);
    }

    private void componentesControl() {
        // Panel de Control (Arriba)
        JLabel l1 = new JLabel("Desde:");
        l1.setBounds(30, 20, 50, 25);
        add(l1);

        comboOrigen = new JComboBox<>(ips);
        comboOrigen.setBounds(80, 20, 120, 25);
        add(comboOrigen);

        JLabel l2 = new JLabel("Hacia:");
        l2.setBounds(220, 20, 50, 25);
        add(l2);

        comboDestino = new JComboBox<>(ips);
        comboDestino.setBounds(270, 20, 120, 25);
        add(comboDestino);

        JLabel l3 = new JLabel("Mensaje:");
        l3.setBounds(410, 20, 70, 25);
        add(l3);

        tMensaje = new JTextField();
        tMensaje.setBounds(480, 20, 200, 25);
        add(tMensaje);

        btnEnviar = new JButton("TRANSMITIR");
        btnEnviar.setBounds(700, 18, 150, 30);
        btnEnviar.setBackground(new Color(0, 150, 0));
        btnEnviar.setForeground(Color.WHITE);
        add(btnEnviar);

        // Monitor de Red (Abajo)
        monitorBus = new JTextArea();
        monitorBus.setEditable(false);
        monitorBus.setBackground(Color.BLACK);
        monitorBus.setForeground(new Color(0, 255, 0));
        monitorBus.setFont(new Font("Monospaced", Font.PLAIN, 12));
        
        JScrollPane scroll = new JScrollPane(monitorBus);
        scroll.setBounds(30, 380, 820, 200);
        add(scroll);

        // Acción de Enviar
        btnEnviar.addActionListener(e -> ejecutarTransmision());
    }

    private void ejecutarTransmision() {
        String origen = (String) comboOrigen.getSelectedItem();
        String destino = (String) comboDestino.getSelectedItem();
        String texto = tMensaje.getText();

        if (texto.isEmpty()) return;

        new Thread(() -> {
            try {
                monitorBus.append("[BUS] Nodo " + origen + " pone datos en el cable...\n");
                cableActivo = true;
                repaint();
                
                Thread.sleep(800); // Simula tiempo de propagación
                
                monitorBus.append("[DIFUSIÓN] El mensaje viaja a los 10 nodos...\n");
                
                for (String ip : ips) {
                    if (ip.equals(destino)) {
                        monitorBus.append(" >> NODO " + ip + ": ¡Es para mí! Mensaje recibido: " + texto + "\n");
                    } else {
                        monitorBus.append(" -- NODO " + ip + ": IP no coincide. Descartando paquete.\n");
                    }
                }
                
                monitorBus.append("----------------------------------------------------------\n");
                cableActivo = false;
                repaint();
                tMensaje.setText("");
            } catch (Exception ex) {}
        }).start();
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Dibujar Bus (Cable Central)
        g2.setStroke(new BasicStroke(8));
        g2.setColor(cableActivo ? Color.YELLOW : Color.DARK_GRAY);
        g2.drawLine(50, 220, 850, 220);

        // Dibujar los 10 Nodos (Computadoras)
        for (int i = 0; i < 10; i++) {
            int x = 80 + (i * 78);
            int yFinal = (i % 2 == 0) ? 150 : 290;
            
            // Cable de conexión
            g2.setStroke(new BasicStroke(2));
            g2.setColor(Color.BLACK);
            g2.drawLine(x, 220, x, yFinal);
            
            // Caja del Nodo
            g2.setColor(new Color(0, 102, 204));
            g2.fillRoundRect(x - 25, (i % 2 == 0) ? 110 : 290, 50, 40, 10, 10);
            
            // Texto de IP
            g2.setColor(Color.BLACK);
            g2.setFont(new Font("Arial", Font.BOLD, 10));
            g2.drawString(".1." + (i+1), x - 12, (i % 2 == 0) ? 105 : 345);
        }

        if (cableActivo) {
            g2.setColor(Color.RED);
            g2.setFont(new Font("Arial", Font.BOLD, 14));
            g2.drawString("<<< SEÑAL ELÉCTRICA EN EL BUS >>>", 330, 210);
        }
    }

    public static void main(String[] args) {
        // Ejecutar el simulador
        new SimuladorBus();
    }
}