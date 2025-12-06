package vistaUribe;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

import modeloArbolBiUribe.ArbolBinario;
import modeloArbolBiUribe.Expresion;
import modeloArbolBiUribe.Nodo;
import modeloArbolBiUribe.RecorridoArbol;
import tipoPilaUribe.*;

public class Ejecutable extends JFrame {

	private JTextField txtPadre, txtIzq, txtDer;
	private JTextField txtExpresion;

	private final PilaLista pila = new PilaLista();
	private Nodo raiz = null;

	class PanelArbol extends JPanel {
		private Nodo raiz;

		public void setRaizUribe(Nodo r) {
			this.raiz = r;
			repaint();
		}

		@Override
		protected void paintComponent(Graphics g) {
			super.paintComponent(g);
			if (raiz != null) {
				drawNodeUribe(g, raiz, getWidth() / 2, 40, getWidth() / 4);
			}
		}

		private void drawNodeUribe(Graphics g, Nodo r, int x, int y, int sep) {
			if (r == null)
				return;

			g.setColor(new Color(205, 170, 125));
			g.fillOval(x - 20, y - 20, 40, 40);
			g.setColor(new Color(101, 67, 33));
			g.drawOval(x - 20, y - 20, 40, 40);

			g.setColor(new Color(101, 67, 33));
			g.drawString(r.getDato().toString(), x - 10, y + 5);

			if (r.getIzdo() != null)
				drawLineUribe(g, x, y, x - sep, y + 70, r.getIzdo(), sep);

			if (r.getDcho() != null)
				drawLineUribe(g, x, y, x + sep, y + 70, r.getDcho(), sep);
		}

		private void drawLineUribe(Graphics g, int x1, int y1, int x2, int y2, Nodo hijo, int sep) {
			g.setColor(new Color(139, 90, 43));
			g.drawLine(x1, y1 + 20, x2, y2 - 20);
			drawNodeUribe(g, hijo, x2, y2, sep / 2);
		}
	}

	private PanelArbol panelDibujo = new PanelArbol();

	public Ejecutable() {
		super("Arbol Binario - Vista Elegante");

		setLayout(new BorderLayout(10, 10));
		setMinimumSize(new Dimension(1200, 700));
		
		getContentPane().setBackground(new Color(245, 235, 220));

		JPanel panelSuperior = createTopPanelUribe();
		add(panelSuperior, BorderLayout.NORTH);

		panelDibujo.setBackground(new Color(255, 248, 240));
		panelDibujo.setBorder(BorderFactory.createCompoundBorder(
			BorderFactory.createEmptyBorder(10, 10, 10, 10),
			BorderFactory.createLineBorder(new Color(139, 90, 43), 2)
		));
		add(panelDibujo, BorderLayout.CENTER);

		JPanel panelInferior = createBottomPanelUribe();
		add(panelInferior, BorderLayout.SOUTH);

		configureActionsUribe();

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setVisible(true);
	}

	private JPanel createTopPanelUribe() {
		JPanel panel = new JPanel();
		panel.setBackground(new Color(222, 200, 168));
		panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
		panel.setBorder(BorderFactory.createCompoundBorder(
			BorderFactory.createEmptyBorder(15, 15, 15, 15),
			BorderFactory.createTitledBorder(
				BorderFactory.createLineBorder(new Color(139, 90, 43), 2),
				"Gestion de Arbol",
				0, 0,
				new Font("Segoe UI", Font.BOLD, 16),
				new Color(101, 67, 33)
			)
		));

		JPanel panelNodo = new JPanel(new GridLayout(1, 3, 10, 0));
		panelNodo.setBackground(new Color(222, 200, 168));
		
		txtPadre = createFieldWithLabelUribe("Padre:", panelNodo);
		txtIzq = createFieldWithLabelUribe("Hijo Izq:", panelNodo);
		txtDer = createFieldWithLabelUribe("Hijo Der:", panelNodo);
		
		panel.add(panelNodo);
		panel.add(Box.createVerticalStrut(10));

		JPanel panelExpresion = new JPanel(new BorderLayout(10, 0));
		panelExpresion.setBackground(new Color(222, 200, 168));
		
		JLabel lblExp = new JLabel("Expresion:");
		lblExp.setFont(new Font("Segoe UI", Font.BOLD, 14));
		lblExp.setForeground(new Color(101, 67, 33));
		panelExpresion.add(lblExp, BorderLayout.WEST);
		
		txtExpresion = new JTextField();
		txtExpresion.setFont(new Font("Segoe UI", Font.PLAIN, 14));
		txtExpresion.setBackground(new Color(255, 248, 240));
		panelExpresion.add(txtExpresion, BorderLayout.CENTER);
		
		panel.add(panelExpresion);

		return panel;
	}

	private JPanel createBottomPanelUribe() {
		JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
		panelPrincipal.setBackground(new Color(222, 200, 168));
		panelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

		JPanel panelIzq = new JPanel(new GridLayout(2, 2, 10, 10));
		panelIzq.setBackground(new Color(222, 200, 168));
		panelIzq.setBorder(BorderFactory.createTitledBorder(
			BorderFactory.createLineBorder(new Color(139, 90, 43), 2),
			"Construccion",
			0, 0,
			new Font("Segoe UI", Font.BOLD, 14),
			new Color(101, 67, 33)
		));
		
		panelIzq.add(createActionButtonUribe("Agregar Nodo", "ADD", new Color(160, 120, 80)));
		panelIzq.add(createActionButtonUribe("Arbol Genealogico", "GEN", new Color(139, 90, 43)));
		panelIzq.add(createActionButtonUribe("Arbol Expresion", "EXP", new Color(139, 90, 43)));
		panelIzq.add(createActionButtonUribe("Limpiar Arbol", "CLEAR", new Color(180, 100, 60)));

		JPanel panelDer = new JPanel(new GridLayout(1, 3, 10, 0));
		panelDer.setBackground(new Color(222, 200, 168));
		panelDer.setBorder(BorderFactory.createTitledBorder(
			BorderFactory.createLineBorder(new Color(139, 90, 43), 2),
			"Recorridos",
			0, 0,
			new Font("Segoe UI", Font.BOLD, 14),
			new Color(101, 67, 33)
		));
		
		panelDer.add(createActionButtonUribe("Preorden", "PRE", new Color(205, 170, 125)));
		panelDer.add(createActionButtonUribe("Inorden", "INO", new Color(205, 170, 125)));
		panelDer.add(createActionButtonUribe("Postorden", "POS", new Color(205, 170, 125)));

		panelPrincipal.add(panelIzq, BorderLayout.WEST);
		panelPrincipal.add(panelDer, BorderLayout.CENTER);

		return panelPrincipal;
	}

	private JTextField createFieldWithLabelUribe(String etiqueta, JPanel panel) {
		JPanel contenedor = new JPanel(new BorderLayout(5, 5));
		contenedor.setBackground(new Color(222, 200, 168));
		
		JLabel lbl = new JLabel(etiqueta);
		lbl.setFont(new Font("Segoe UI", Font.BOLD, 14));
		lbl.setForeground(new Color(101, 67, 33));
		contenedor.add(lbl, BorderLayout.NORTH);
		
		JTextField txt = new JTextField();
		txt.setFont(new Font("Segoe UI", Font.PLAIN, 14));
		txt.setBackground(new Color(255, 248, 240));
		contenedor.add(txt, BorderLayout.CENTER);
		
		panel.add(contenedor);
		return txt;
	}

	private JButton createActionButtonUribe(String texto, String comando, Color color) {
		JButton btn = new JButton(texto);
		btn.setActionCommand(comando);
		btn.setBackground(color);
		btn.setForeground(Color.WHITE);
		btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
		btn.setFocusPainted(false);
		btn.setBorder(BorderFactory.createCompoundBorder(
			BorderFactory.createLineBorder(new Color(101, 67, 33), 1),
			BorderFactory.createEmptyBorder(8, 15, 8, 15)
		));
		btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
		
		btn.addMouseListener(new MouseAdapter() {
			public void mouseEntered(MouseEvent e) {
				btn.setBackground(color.brighter());
			}
			public void mouseExited(MouseEvent e) {
				btn.setBackground(color);
			}
		});
		
		return btn;
	}

	private void configureActionsUribe() {

		ActionListener accion = e -> {

			switch (e.getActionCommand()) {

			case "ADD" -> {
				String p = txtPadre.getText();
				String i = txtIzq.getText();
				String d = txtDer.getText();

				pila.pushPila(new String[] { p, i, d });

				JOptionPane.showMessageDialog(this,
						"Nodo agregado a la pila:\nPadre: " + p + "\nIzq: " + i + "\nDer: " + d,
						"Exito",
						JOptionPane.INFORMATION_MESSAGE);
			}

			case "GEN" -> {
				try {
					raiz = buildTreeFromStackUribe();
					panelDibujo.setRaizUribe(raiz);
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(this, 
						"Error generando arbol.\nAsegurate de agregar nodos.",
						"Error",
						JOptionPane.ERROR_MESSAGE);
				}
			}

			case "EXP" -> {
				try {
					raiz = Expresion.crearArbolExpresion(txtExpresion.getText());
					panelDibujo.setRaizUribe(raiz);
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(this, 
						"Expresion invalida.",
						"Error",
						JOptionPane.ERROR_MESSAGE);
				}
			}

			case "CLEAR" -> {
				raiz = null;
				pila.limpiarPila();
				panelDibujo.setRaizUribe(null);
				txtPadre.setText("");
				txtIzq.setText("");
				txtDer.setText("");
				txtExpresion.setText("");
			}

			case "PRE" -> {
				if (raiz != null) {
					String resultado = RecorridoArbol.preordenString(raiz);
					JOptionPane.showMessageDialog(this, 
						"Preorden: " + resultado,
						"Recorrido Preorden",
						JOptionPane.INFORMATION_MESSAGE);
					System.out.println("Preorden: " + resultado);
				}
			}

			case "INO" -> {
				if (raiz != null) {
					String resultado = RecorridoArbol.inordenString(raiz);
					JOptionPane.showMessageDialog(this, 
						"Inorden: " + resultado,
						"Recorrido Inorden",
						JOptionPane.INFORMATION_MESSAGE);
					System.out.println("Inorden: " + resultado);
				}
			}

			case "POS" -> {
				if (raiz != null) {
					String resultado = RecorridoArbol.postordenString(raiz);
					JOptionPane.showMessageDialog(this, 
						"Postorden: " + resultado,
						"Recorrido Postorden",
						JOptionPane.INFORMATION_MESSAGE);
					System.out.println("Postorden: " + resultado);
				}
			}
			}
		};

		registerActionsInComponentsUribe(getContentPane(), accion);
	}

	private void registerActionsInComponentsUribe(Container contenedor, ActionListener accion) {
		for (Component c : contenedor.getComponents()) {
			if (c instanceof JButton) {
				((JButton) c).addActionListener(accion);
			} else if (c instanceof Container) {
				registerActionsInComponentsUribe((Container) c, accion);
			}
		}
	}

	private Nodo buildTreeFromStackUribe() throws Exception {

		java.util.HashMap<String, Nodo> mapa = new java.util.HashMap<>();
		java.util.HashSet<String> hijos = new java.util.HashSet<>();

		while (!pila.pilaVacia()) {
			String[] datos = (String[]) pila.popPila();

			String padre = datos[0];
			String izq = datos[1];
			String der = datos[2];

			Nodo padreNodo = mapa.getOrDefault(padre, new Nodo(padre));
			mapa.put(padre, padreNodo);

			if (!izq.isEmpty()) {
				Nodo iz = mapa.getOrDefault(izq, new Nodo(izq));
				padreNodo.subarbolIzdo(iz);
				mapa.put(izq, iz);
				hijos.add(izq);
			}

			if (!der.isEmpty()) {
				Nodo de = mapa.getOrDefault(der, new Nodo(der));
				padreNodo.subarbolDcho(de);
				mapa.put(der, de);
				hijos.add(der);
			}
		}

		for (String nombre : mapa.keySet()) {
			if (!hijos.contains(nombre)) {
				return mapa.get(nombre);
			}
		}

		return null;
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(Ejecutable::new);
	}
}