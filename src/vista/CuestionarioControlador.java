package vista;

import entidades.Cliente;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;

public class CuestionarioControlador {

    @FXML private Label lblrespuestas;

    @FXML private RadioButton rad1a, rad1b, rad1c, rad1d;
    @FXML private RadioButton rad2a, rad2b, rad2c, rad2d;
    @FXML private RadioButton rad3a, rad3b, rad3c, rad3d;
    @FXML private RadioButton rad4a, rad4b, rad4c, rad4d;
    @FXML private RadioButton rad5a, rad5b, rad5c, rad5d;
    @FXML private RadioButton rad6a, rad6b, rad6c, rad6d;
    @FXML private RadioButton rad7a, rad7b, rad7c, rad7d;
    @FXML private RadioButton rad8a, rad8b, rad8c, rad8d;
    @FXML private RadioButton rad9a, rad9b, rad9c, rad9d;
    @FXML private RadioButton rad10a, rad10b, rad10c, rad10d;

    private Cliente cliente = new Cliente();


    private ToggleGroup g1 = new ToggleGroup();
    private ToggleGroup g2 = new ToggleGroup();
    private ToggleGroup g3 = new ToggleGroup();
    private ToggleGroup g4 = new ToggleGroup();
    private ToggleGroup g5 = new ToggleGroup();
    private ToggleGroup g6 = new ToggleGroup();
    private ToggleGroup g7 = new ToggleGroup();
    private ToggleGroup g8 = new ToggleGroup();
    private ToggleGroup g9 = new ToggleGroup();
    private ToggleGroup g10 = new ToggleGroup();

    @FXML
    public void initialize() {

        // grupo 1
        rad1a.setToggleGroup(g1);
        rad1b.setToggleGroup(g1);
        rad1c.setToggleGroup(g1);
        rad1d.setToggleGroup(g1);

        // grupo 2
        rad2a.setToggleGroup(g2);
        rad2b.setToggleGroup(g2);
        rad2c.setToggleGroup(g2);
        rad2d.setToggleGroup(g2);

        // grupo 3
        rad3a.setToggleGroup(g3);
        rad3b.setToggleGroup(g3);
        rad3c.setToggleGroup(g3);
        rad3d.setToggleGroup(g3);

        // grupo 4
        rad4a.setToggleGroup(g4);
        rad4b.setToggleGroup(g4);
        rad4c.setToggleGroup(g4);
        rad4d.setToggleGroup(g4);

        // grupo 5
        rad5a.setToggleGroup(g5);
        rad5b.setToggleGroup(g5);
        rad5c.setToggleGroup(g5);
        rad5d.setToggleGroup(g5);

        // grupo 6
        rad6a.setToggleGroup(g6);
        rad6b.setToggleGroup(g6);
        rad6c.setToggleGroup(g6);
        rad6d.setToggleGroup(g6);

        // grupo 7
        rad7a.setToggleGroup(g7);
        rad7b.setToggleGroup(g7);
        rad7c.setToggleGroup(g7);
        rad7d.setToggleGroup(g7);

        // grupo 8
        rad8a.setToggleGroup(g8);
        rad8b.setToggleGroup(g8);
        rad8c.setToggleGroup(g8);
        rad8d.setToggleGroup(g8);

        // grupo 9
        rad9a.setToggleGroup(g9);
        rad9b.setToggleGroup(g9);
        rad9c.setToggleGroup(g9);
        rad9d.setToggleGroup(g9);

        // grupo 10
        rad10a.setToggleGroup(g10);
        rad10b.setToggleGroup(g10);
        rad10c.setToggleGroup(g10);
        rad10d.setToggleGroup(g10);
    }

    @FXML
    public void enviarRespuesta() {

        try {

            // 🔥 SOLO ENVIAR RESPUESTAS AL SERVIDOR
            String respuestas =
                    (getRespuesta(g1)) + "," +
                            (getRespuesta(g2)) + "," +
                            (getRespuesta(g3)) + "," +
                            (getRespuesta(g4)) + "," +
                            (getRespuesta(g5)) + "," +
                            (getRespuesta(g6)) + "," +
                            (getRespuesta(g7)) + "," +
                            (getRespuesta(g8)) + "," +
                            (getRespuesta(g9)) + "," +
                            (getRespuesta(g10));

            String resultado = cliente.enviar("127.0.0.1", 5000, 1, respuestas);

            lblrespuestas.setText(resultado);

            limpiar();

        } catch (Exception e) {
            lblrespuestas.setText("Error de conexión con servidor");
        }
    }

    private String getRespuesta(ToggleGroup g) {
        if (g.getSelectedToggle() == null) return "-";
        RadioButton rb = (RadioButton) g.getSelectedToggle();
        return rb.getText().substring(0, 1); // A, B, C o D
    }

    private void limpiar() {
        g1.selectToggle(null);
        g2.selectToggle(null);
        g3.selectToggle(null);
        g4.selectToggle(null);
        g5.selectToggle(null);
        g6.selectToggle(null);
        g7.selectToggle(null);
        g8.selectToggle(null);
        g9.selectToggle(null);
        g10.selectToggle(null);
    }
}