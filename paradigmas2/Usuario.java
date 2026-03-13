
package paradigmas2;

import javax.swing.*;
import java.awt.Color;

public class Usuario extends JFrame {
    JTextField tDestino, tMensaje;
    JTextArea monitor;
    String miIP;
    BusComun bus;

    public Usuario(String ip, BusComun busRef) {
        this.miIP = ip;
        this.bus = busRef;
        setTitle("Terminal: " + miIP);
        setSize(280, 320);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        componentes();
    }

    private void componentes() {
        JLabel l1 = new JLabel("IP Destino:");
        l1.setBounds(10, 10, 80, 25);
        add(l1);

        tDestino = new JTextField();
        tDestino.setBounds(100, 10, 150, 25);
        add(tDestino);

        JLabel l2 = new JLabel("Mensaje:");
        l2.setBounds(10, 45, 80, 25);
        add(l2);

        tMensaje = new JTextField();
        tMensaje.setBounds(100, 45, 150, 25);
        add(tMensaje);

        JButton btn = new JButton("TRANSMITIR");
        btn.setBounds(10, 80, 240, 30);
        add(btn);

        monitor = new JTextArea();
        monitor.setEditable(false);
        monitor.setBackground(Color.BLACK);
        monitor.setForeground(Color.GREEN);
        JScrollPane sp = new JScrollPane(monitor);
        sp.setBounds(10, 120, 240, 140);
        add(sp);

        btn.addActionListener(e -> {
            bus.enviarTransmision(new Mensaje(miIP, tDestino.getText(), tMensaje.getText()));
        });
    }

    public void recibir(Mensaje m) {
        if (m.getDestino().equals(this.miIP)) {
            monitor.append(">> RECIBIDO: " + m.getContenido() + "\n");
        } else {
            monitor.append("Paquete para " + m.getDestino() + " ignorado.\n");
        }
    }
}