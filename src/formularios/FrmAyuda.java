package formularios;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.SwingConstants;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class FrmAyuda extends JFrame implements ActionListener {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JLabel lblDayana;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					FrmAyuda frame = new FrmAyuda();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public FrmAyuda() {
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setTitle("Acerca de Nosotros");
        setBounds(100, 100, 450, 218);
        getContentPane().setLayout(null);
        setLocationRelativeTo(null);

		JLabel lblSistemM = new JLabel("SISTEMA DE MATRICULAS");
		lblSistemM.setHorizontalAlignment(SwingConstants.CENTER);
		lblSistemM.setFont(new Font("Arial", Font.BOLD, 18));
		lblSistemM.setBounds(10, 11, 414, 30);
		getContentPane().add(lblSistemM);
		
		JLabel lblAutores = new JLabel("Autores");
		lblAutores.setHorizontalAlignment(SwingConstants.CENTER);
		lblAutores.setFont(new Font("Arial", Font.BOLD, 12));
		lblAutores.setBounds(10, 52, 414, 14);
		getContentPane().add(lblAutores);
		
		lblDayana = new JLabel("Dayana Miranda del Castillo\r\n");
		lblDayana.setHorizontalAlignment(SwingConstants.CENTER);
		lblDayana.setFont(new Font("Arial", Font.PLAIN, 12));
		lblDayana.setBounds(10, 77, 414, 14);
		getContentPane().add(lblDayana);
		
		JLabel lblNaomi = new JLabel("Naomi");
		lblNaomi.setFont(new Font("Arial", Font.PLAIN, 12));
		lblNaomi.setHorizontalAlignment(SwingConstants.CENTER);
		lblNaomi.setBounds(10, 102, 414, 14);
		getContentPane().add(lblNaomi);
		
		JLabel lblElias = new JLabel("Elias Estrada Jorge Luis");
		lblElias.setFont(new Font("Arial", Font.PLAIN, 12));
		lblElias.setHorizontalAlignment(SwingConstants.CENTER);
		lblElias.setBounds(10, 127, 414, 14);
		getContentPane().add(lblElias);
		
		JLabel lblJhonatan = new JLabel(" Jhonatan");
		lblJhonatan.setFont(new Font("Arial", Font.PLAIN, 12));
		lblJhonatan.setHorizontalAlignment(SwingConstants.CENTER);
		lblJhonatan.setBounds(20, 152, 404, 14);
		getContentPane().add(lblJhonatan);

	}
	public void actionPerformed(ActionEvent arg0) {
	}
}

