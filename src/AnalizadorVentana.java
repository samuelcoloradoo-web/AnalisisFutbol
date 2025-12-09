import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

public class AnalizadorVentana extends JFrame {

    // Componentes visuales
    private JTextField txtEquipo;
    private JLabel lblVictorias, lblDerrotas, lblEmpates, lblGoles;
    private ArrayList<Partido> listaPartidos = new ArrayList<>();

    public AnalizadorVentana() {
        // Configuración básica de la ventana
        setTitle("Analizador FIFA");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(6, 1)); // Diseño simple de arriba a abajo

        // Cargar los datos apenas inicie la ventana
        cargarDatos();

        // 1. Panel de Búsqueda
        JPanel panelBusqueda = new JPanel();
        panelBusqueda.add(new JLabel("Equipo:"));
        txtEquipo = new JTextField(15);
        panelBusqueda.add(txtEquipo);
        JButton btnBuscar = new JButton("Buscar");
        panelBusqueda.add(btnBuscar);
        add(panelBusqueda);

        // 2. Etiquetas de Resultados (Victorias, Derrotas, Empates, Goles)
        lblVictorias = new JLabel("Victorias: 0", SwingConstants.CENTER);
        lblDerrotas = new JLabel("Derrotas: 0", SwingConstants.CENTER);
        lblEmpates = new JLabel("Empates: 0", SwingConstants.CENTER);
        lblGoles = new JLabel("Goles a Favor: 0", SwingConstants.CENTER);

        add(lblVictorias);
        add(lblDerrotas);
        add(lblEmpates);
        add(lblGoles);

        // 3. Acción del Botón
        btnBuscar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                analizarEquipo(txtEquipo.getText().trim());
            }
        });
    }

    // Método para leer el CSV
    private void cargarDatos() {
        try (BufferedReader br = new BufferedReader(new FileReader("results.csv"))) {
            String linea;
            br.readLine(); // Saltar cabecera
            while ((linea = br.readLine()) != null) {
                // Formato esperado CSV: date,home_team,away_team,home_score,away_score,...
                String[] datos = linea.split(",");
                // Ajusta estos índices si tu CSV es diferente
                String local = datos[1];
                String visit = datos[2];
                int gLocal = Integer.parseInt(datos[3]);
                int gVisit = Integer.parseInt(datos[4]);

                listaPartidos.add(new Partido(local, visit, gLocal, gVisit));
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error leyendo results.csv: " + e.getMessage());
        }
    }

    // Método con la lógica de estadísticas
    private void analizarEquipo(String equipo) {
        int v = 0, d = 0, e = 0, goles = 0;

        for (Partido p : listaPartidos) {
            // Caso: Equipo jugó de LOCAL
            if (p.equipoLocal.equalsIgnoreCase(equipo)) {
                goles += p.golesLocal;
                if (p.golesLocal > p.golesVisitante) v++;
                else if (p.golesLocal < p.golesVisitante) d++;
                else e++;
            }
            // Caso: Equipo jugó de VISITANTE
            else if (p.equipoVisitante.equalsIgnoreCase(equipo)) {
                goles += p.golesVisitante;
                if (p.golesVisitante > p.golesLocal) v++;
                else if (p.golesVisitante < p.golesLocal) d++;
                else e++;
            }
        }
        // Actualizar interfaz
        lblVictorias.setText("Victorias: " + v);
        lblDerrotas.setText("Derrotas: " + d);
        lblEmpates.setText("Empates: " + e);
        lblGoles.setText("Goles a Favor: " + goles);
    }

    public static void main(String[] args) {
        new AnalizadorVentana().setVisible(true);
    }
}