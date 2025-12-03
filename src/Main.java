import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class Main extends Application {

    private ContatoDAO dao = new ContatoDAO();

    private ListView<Contato> listaView = new ListView<>();

    private TextField txtNome = new TextField();
    private TextField txtTelefone = new TextField();
    private TextField txtEmail = new TextField();

    @Override
    public void start(Stage stage) {

        atualizarLista();

        VBox box = new VBox(10);
        box.setPadding(new Insets(15));

        txtNome.setPromptText("Nome");
        txtTelefone.setPromptText("Telefone");
        txtEmail.setPromptText("Email");

        Button btnAdd = new Button("Adicionar");
        Button btnEditar = new Button("Editar");
        Button btnExcluir = new Button("Excluir");

        btnAdd.setOnAction(e -> adicionar());
        btnEditar.setOnAction(e -> editar());
        btnExcluir.setOnAction(e -> excluir());

        listaView.setOnMouseClicked(e -> preencherCampos());

        box.getChildren().addAll(
                new Label("Nome:"), txtNome,
                new Label("Telefone:"), txtTelefone,
                new Label("Email:"), txtEmail,
                btnAdd, btnEditar, btnExcluir,
                new Label("Contatos:"), listaView
        );

        Scene scene = new Scene(box, 400, 600);
        stage.setScene(scene);
        stage.setTitle("Agenda de Contatos");
        stage.show();
    }

    private void adicionar() {
        dao.salvarContato(new Contato(0, txtNome.getText(), txtTelefone.getText(), txtEmail.getText()));
        atualizarLista();
    }

    private void editar() {
        Contato selecionado = listaView.getSelectionModel().getSelectedItem();
        if (selecionado == null) return;

        selecionado.setNome(txtNome.getText());
        selecionado.setTelefone(txtTelefone.getText());
        selecionado.setEmail(txtEmail.getText());

        dao.atualizarContato(selecionado);
        atualizarLista();
    }

    private void excluir() {
        Contato selecionado = listaView.getSelectionModel().getSelectedItem();
        if (selecionado == null) return;

        dao.excluirContato(selecionado.getId());
        atualizarLista();
    }

    private void preencherCampos() {
        Contato c = listaView.getSelectionModel().getSelectedItem();
        if (c == null) return;

        txtNome.setText(c.getNome());
        txtTelefone.setText(c.getTelefone());
        txtEmail.setText(c.getEmail());
    }

    private void atualizarLista() {
        listaView.getItems().setAll(dao.listarContatos());
    }

    public static void main(String[] args) {
        launch(args);
    }
}
