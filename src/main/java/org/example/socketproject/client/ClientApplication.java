package org.example.socketproject.client;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class ClientApplication extends Application {

    private ClientController clientController;

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(ClientApplication.class.getResource("chat.fxml"));
        Parent root = loader.load();
        this.clientController = loader.getController();

        Scene scene = new Scene(root, 900, 600);
        stage.setTitle("Chat LAN - Client");
        stage.setMinWidth(800);
        stage.setMinHeight(500);
        stage.setScene(scene);

        // Quand on ferme la fenêtre, on déconnecte proprement le client
        stage.setOnCloseRequest(event -> {
            if (clientController != null) {
                clientController.shutdown();
            }
        });

        stage.show();
    }

    @Override
    public void stop() {
        if (clientController != null) {
            clientController.shutdown();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}

