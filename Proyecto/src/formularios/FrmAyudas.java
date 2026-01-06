package formularios;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.io.*;
import java.net.URL;
import javax.sound.sampled.*;

public class FrmAyudas extends JFrame implements ActionListener {
    private static final long serialVersionUID = 1L;
    private JButton btnImagen1, btnImagen2, btnImagen3;
    private JPanel panel;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                FrmAyudas frame = new FrmAyudas();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public FrmAyudas() {
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setTitle("Acerca de Nosotros");
        setBounds(100, 100, 500, 350);
        setLocationRelativeTo(null);
        getContentPane().setLayout(null);

        JLabel lblSistemM = new JLabel("SISTEMA DE MATRICULAS");
        lblSistemM.setBounds(10, 11, 460, 30);
        lblSistemM.setHorizontalAlignment(SwingConstants.CENTER);
        lblSistemM.setFont(new Font("Arial", Font.BOLD, 18));
        getContentPane().add(lblSistemM);

        JLabel lblAutores = new JLabel("Autores");
        lblAutores.setBounds(10, 52, 460, 14);
        lblAutores.setHorizontalAlignment(SwingConstants.CENTER);
        lblAutores.setFont(new Font("Arial", Font.BOLD, 12));
        getContentPane().add(lblAutores);

        JLabel lblDayana = new JLabel("Dayana Miranda del Castillo");
        lblDayana.setBounds(10, 77, 460, 14);
        lblDayana.setHorizontalAlignment(SwingConstants.CENTER);
        lblDayana.setFont(new Font("Arial", Font.PLAIN, 12));
        getContentPane().add(lblDayana);

        JLabel lblNaomi = new JLabel("Naomi");
        lblNaomi.setBounds(10, 102, 460, 14);
        lblNaomi.setFont(new Font("Arial", Font.PLAIN, 12));
        lblNaomi.setHorizontalAlignment(SwingConstants.CENTER);
        getContentPane().add(lblNaomi);

        JLabel lblElias = new JLabel("Elias Estrada Jorge Luis");
        lblElias.setBounds(10, 127, 460, 14);
        lblElias.setFont(new Font("Arial", Font.PLAIN, 12));
        lblElias.setHorizontalAlignment(SwingConstants.CENTER);
        getContentPane().add(lblElias);

        JLabel lblJhonatan = new JLabel("Jhonatan");
        lblJhonatan.setBounds(10, 152, 460, 14);
        lblJhonatan.setFont(new Font("Arial", Font.PLAIN, 12));
        lblJhonatan.setHorizontalAlignment(SwingConstants.CENTER);
        getContentPane().add(lblJhonatan);

        // Panel para imágenes
        panel = new JPanel();
        panel.setBounds(10, 180, 460, 120);
        panel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));
        getContentPane().add(panel);

        btnImagen1 = crearBotonConImagen("images/Dayana.jpg");
        btnImagen2 = crearBotonConImagen("images/jorge.jpg");
        btnImagen3 = crearBotonConImagen("images/naomi.jpg"); // Corregida la extensión

        btnImagen1.addActionListener(this);
        btnImagen2.addActionListener(this);
        btnImagen3.addActionListener(this);

        panel.add(btnImagen1);
        panel.add(btnImagen2);
        panel.add(btnImagen3);
        
        JButton btnImagen1_1 = new JButton((Icon) null);
        panel.add(btnImagen1_1);
        
        JButton btnImagen1_2 = new JButton((Icon) null);
        panel.add(btnImagen1_2);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnImagen1 || e.getSource() == btnImagen2 || e.getSource() == btnImagen3) {
            reproducirSonido("images/sonido.wav");
        }
    }

    private JButton crearBotonConImagen(String ruta) {
        URL url = getClass().getClassLoader().getResource(ruta);
        if (url == null) {
            System.err.println("Imagen no encontrada: " + ruta);
            return new JButton("No encontrada");
        }
        ImageIcon icono = new ImageIcon(url);
        Image img = icono.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        return new JButton(new ImageIcon(img));
    }

    private void reproducirSonido(String ruta) {
        try {
            InputStream audioSrc = getClass().getClassLoader().getResourceAsStream(ruta);
            if (audioSrc == null) {
               
            }
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(new BufferedInputStream(audioSrc));
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
