package formularios;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.awt.Font;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.KeyStroke;
import javax.swing.SwingConstants;

import java.awt.event.KeyEvent;
import java.awt.event.InputEvent;
import java.awt.Color;

public class FrmPrincipal extends JFrame implements ActionListener {

	private JPanel contentPane;
	private JMenuBar menuBar;
	private JMenu mnAyuda;
	private JMenu mnMantenimiento;
	private JMenu mnRegistro;
	private JMenu mnConsulta;
	private JMenu mnReporte;
	private JMenuItem mntmAcercaDeColegio;
	private JMenuItem mntmMantAlumno;
	private JMenuItem mntmMantCurso;
	private JMenuItem mntmRegRetiro;
	private JMenuItem mntmRegMatricula;
	private JMenuItem mntmConsAlumno;
	private JMenuItem mntmConsCurso;
	private JMenuItem mntmConsMatricula;
	private JMenuItem mntmConsRetiro;
	private JMenuItem mntmAlumMatPendiente;
	private JMenuItem mntmAlumMatVigente;
	private JMenuItem mntmAlumMatCurso;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					FrmPrincipal frame = new FrmPrincipal();
					frame.setLocationRelativeTo(null);
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public FrmPrincipal() {

		setTitle("REGISTRO Y MATRICULA DE ALUMNOS");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 635, 474);
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 870, 700);
		
		menuBar = new JMenuBar();
		setJMenuBar(menuBar);
		
		mnAyuda = new JMenu("Ayuda");
		mnAyuda.setMnemonic('A');
		menuBar.add(mnAyuda);
		
		mntmAcercaDeColegio = new JMenuItem("Acerca de Colegio");
		mntmAcercaDeColegio.addActionListener(this);
		mntmAcercaDeColegio.setHorizontalAlignment(SwingConstants.CENTER);
		mnAyuda.add(mntmAcercaDeColegio);
		
		mnMantenimiento = new JMenu("Mantenimiento");
		mnMantenimiento.setMnemonic('M');
		menuBar.add(mnMantenimiento);
		
		mntmMantAlumno = new JMenuItem("Alumno");
		mntmMantAlumno.addActionListener(this);
		mnMantenimiento.add(mntmMantAlumno);
		
		mntmMantCurso = new JMenuItem("Curso");
		mntmMantCurso.addActionListener(this);
		mnMantenimiento.add(mntmMantCurso);
		
		mnRegistro = new JMenu("Registro");
		mnRegistro.setMnemonic('R');
		menuBar.add(mnRegistro);
		
		mntmRegMatricula = new JMenuItem("Matricula");
		mntmRegMatricula.addActionListener(this);
		mnRegistro.add(mntmRegMatricula);
		
		mntmRegRetiro = new JMenuItem("Retiro");
		mntmRegRetiro.addActionListener(this);
		mnRegistro.add(mntmRegRetiro);
		
		mnConsulta = new JMenu("Consulta");
		mnConsulta.setMnemonic('C');
		menuBar.add(mnConsulta);
		
		mntmConsAlumno = new JMenuItem("Alumno");
		mntmConsAlumno.addActionListener(this);
		mnConsulta.add(mntmConsAlumno);
		
		mntmConsCurso = new JMenuItem("Curso");
		mntmConsCurso.addActionListener(this);
		mnConsulta.add(mntmConsCurso);
		
		mntmConsMatricula = new JMenuItem("Matricula");
		mntmConsMatricula.addActionListener(this);
		mnConsulta.add(mntmConsMatricula);
		
		mntmConsRetiro = new JMenuItem("Retiro");
		mntmConsRetiro.addActionListener(this);
		mnConsulta.add(mntmConsRetiro);
		
		mnReporte = new JMenu("Reporte");
		mnReporte.setMnemonic('p');
		menuBar.add(mnReporte);
		
		mntmAlumMatPendiente = new JMenuItem("Matriculas Pendientes");
		mntmAlumMatPendiente.addActionListener(this);
		mnReporte.add(mntmAlumMatPendiente);
		
		mntmAlumMatVigente = new JMenuItem("Matriculas Vigentes");
		mntmAlumMatVigente.addActionListener(this);
		mnReporte.add(mntmAlumMatVigente);
		
		mntmAlumMatCurso = new JMenuItem("Matriculas por Cursos");
		mntmAlumMatCurso.addActionListener(this);
		mnReporte.add(mntmAlumMatCurso);
		contentPane = new JPanel();
		contentPane.setBackground(Color.BLUE);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(new BorderLayout(0, 0));
		setContentPane(contentPane);
	}

	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == mntmAlumMatCurso) {
			actionPerformedMntmAlumMatCurso(e);
		}
		if (e.getSource() == mntmAlumMatVigente) {
			actionPerformedMntmAlumMatVigente(e);
		}
		if (e.getSource() == mntmAlumMatPendiente) {
			actionPerformedMntmAlumMatPendiente(e);
		}
		if (e.getSource() == mntmConsRetiro) {
			actionPerformedMntmConsRetiro(e);
		}
		if (e.getSource() == mntmConsMatricula) {
			actionPerformedMntmConsMatricula(e);
		}
		if (e.getSource() == mntmConsCurso) {
			actionPerformedMntmConsCurso(e);
		}
		if (e.getSource() == mntmConsAlumno) {
			actionPerformedMntmConsAlumno(e);
		}
		if (e.getSource() == mntmRegRetiro) {
			actionPerformedMntmRegRetiro(e);
		}
		if (e.getSource() == mntmRegMatricula) {
			actionPerformedMntmRegMatricula(e);
		}
		if (e.getSource() == mntmMantCurso) {
			actionPerformedMntmMantCurso(e);
		}
		if (e.getSource() == mntmMantAlumno) {
			actionPerformedMntmMantAlumno(e);
		}
		if (e.getSource() == mntmAcercaDeColegio) {
			actionPerformedMntmAcercaDeColegio(e);
		}
	}
	protected void actionPerformedMntmAcercaDeColegio(ActionEvent e) {
		FrmAyuda ayuda = new FrmAyuda();
		ayuda.setVisible(true);
	}
	protected void actionPerformedMntmMantAlumno(ActionEvent e) {
		DlgMantAlumno mantAlumno = new DlgMantAlumno();
		mantAlumno.setModal(true);
		mantAlumno.setLocationRelativeTo(this);
		mantAlumno.setVisible(true);
	}
	protected void actionPerformedMntmMantCurso(ActionEvent e) {
		DlgMantCurso mantCurso = new DlgMantCurso();
		mantCurso.setModal(true);
		mantCurso.setLocationRelativeTo(this);
		mantCurso.setVisible(true);
	}
	
	protected void actionPerformedMntmRegMatricula(ActionEvent e) {
		DlgRegMatricula regMatricula = new DlgRegMatricula();
		regMatricula.setModal(true);
		regMatricula.setLocationRelativeTo(this);
		regMatricula.setVisible(true);
	}
	
	protected void actionPerformedMntmRegRetiro(ActionEvent e) {
		DlgRegRetiro regRetiro = new DlgRegRetiro();
		regRetiro.setModal(true);
		regRetiro.setLocationRelativeTo(this);
		regRetiro.setVisible(true);
	}
	
	protected void actionPerformedMntmConsAlumno(ActionEvent e) {
		DlgConsultaAlumno consultaAlumno = new DlgConsultaAlumno();
		consultaAlumno.setModal(true);
		consultaAlumno.setLocationRelativeTo(this);
		consultaAlumno.setVisible(true);
	}
	
	protected void actionPerformedMntmConsCurso(ActionEvent e) {
		DlgConsultaCurso consultaCurso = new DlgConsultaCurso();
		consultaCurso.setModal(true);
		consultaCurso.setLocationRelativeTo(this);
		consultaCurso.setVisible(true);
	}
	
	protected void actionPerformedMntmConsMatricula(ActionEvent e) {
		DlgConsultaMatricula consultaMatricula = new DlgConsultaMatricula();
		consultaMatricula.setModal(true);
		consultaMatricula.setLocationRelativeTo(this);
		consultaMatricula.setVisible(true);
	}
	
	protected void actionPerformedMntmConsRetiro(ActionEvent e) {
		DlgConsultaRetiro consultaRetiro = new DlgConsultaRetiro();
		consultaRetiro.setModal(true);
		consultaRetiro.setLocationRelativeTo(this);
		consultaRetiro.setVisible(true);
	}
	
	protected void actionPerformedMntmAlumMatPendiente(ActionEvent e) {
		DlgReporteAMP reporteAMP = new DlgReporteAMP();
		reporteAMP.setModal(true);
		reporteAMP.setLocationRelativeTo(this);
		reporteAMP.setVisible(true);
	}
	
	protected void actionPerformedMntmAlumMatVigente(ActionEvent e) {
		DlgReporteAMV reporteAMV = new DlgReporteAMV();
		reporteAMV.setModal(true);
		reporteAMV.setLocationRelativeTo(this);
		reporteAMV.setVisible(true);
	}
	
	protected void actionPerformedMntmAlumMatCurso(ActionEvent e) {
		DlgReporteAMC reporteAMC = new DlgReporteAMC();
		reporteAMC.setModal(true);
		reporteAMC.setLocationRelativeTo(this);
		reporteAMC.setVisible(true);
	}
}
