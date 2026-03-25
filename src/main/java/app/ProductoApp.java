
package app;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import modelo.Producto;
import modelo.Categoria;
public class ProductoApp extends Application{
    private ObservableList<Producto> productos = FXCollections.observableArrayList();
    @Override
    public void start(Stage stage) {
        Label lblTitulo = new Label("Gestor de Productos");
        lblTitulo.getStyleClass().add("titulo");

        TextField txtCodigo = new TextField();
        TextField txtNombreProducto = new TextField();
        TextField txtNombreCategoria = new TextField();
        TextField txtDescripcion = new TextField();

        txtCodigo.setPromptText("Ej. #12345");
        txtNombreProducto.setPromptText("Ej. Papitas");
        txtNombreCategoria.setPromptText("Ej. Golosinas");
        txtDescripcion.setPromptText("Descripción del producto");

        Button btnAgregar = new Button("Agregar curso");
        Button btnLimpiar = new Button("Limpiar");
        btnLimpiar.getStyleClass().add("buttonLimpiar");
        
        ListView<Producto> lstCursos = new ListView<>(productos);

        GridPane formulario = new GridPane();
        formulario.setHgap(10);
        formulario.setVgap(10);
        formulario.setPadding(new Insets(15));

        formulario.add(new Label("Código:"), 0, 0);
        formulario.add(txtCodigo, 1, 0);

        formulario.add(new Label("Nombre del producto:"), 0, 1);
        formulario.add(txtNombreProducto, 1, 1);

        formulario.add(new Label("Categoria:"), 0, 2);
        formulario.add(txtNombreCategoria, 1, 2);

        formulario.add(new Label("Descripción del Producto:"), 0, 3);
        formulario.add(txtDescripcion, 1, 3);

        formulario.add(btnAgregar, 1, 4);
        formulario.add(btnLimpiar, 1, 5);

        VBox panelDerecho = new VBox(10, new Label("Productos registrados"), lstCursos);
        panelDerecho.setPadding(new Insets(15));

        BorderPane root = new BorderPane();
        root.setTop(lblTitulo);
        BorderPane.setMargin(lblTitulo, new Insets(15, 15, 0, 15));
        root.setCenter(formulario);
        root.setRight(panelDerecho);

        btnAgregar.setOnAction(e -> {
            String codigo = txtCodigo.getText().trim();
            String nombreProducto = txtNombreProducto.getText().trim();
            String nombreCategoria = txtNombreCategoria.getText().trim();
            String descripcion = txtDescripcion.getText().trim();

            if (codigo.isEmpty() || nombreProducto.isEmpty() || nombreCategoria.isEmpty() || descripcion.isEmpty()) {
                mostrarAlerta("Todos los campos son obligatorios.");
                return;
            }
            if(codigo.length() < 3){
                mostrarAlerta("El codigo debe tener al menos 3 diigitos");
                return;
            }
       btnLimpiar.setOnAction(eh ->{
            lstCursos.getItems().clear();//Limpia solo los daatos registrados
            
        });
       
            Categoria categoria = new Categoria(nombreCategoria);


            Producto producto = new Producto(codigo, nombreProducto, categoria,descripcion);
            productos.add(producto);

            txtCodigo.clear();
            txtNombreProducto.clear();
            txtNombreCategoria.clear();
            txtDescripcion.clear();
        });

        Scene scene = new Scene(root, 760, 420);
        scene.getStylesheets().add(getClass().getResource("/recursos/estilos.css").toExternalForm());

        stage.setTitle("Gestor de Productos");
        stage.setScene(scene);
        stage.show();
    }

    private void mostrarAlerta(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.WARNING);
        alerta.setHeaderText("Validación");
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }

}
