package edu.farmingdale.csc311_gui_basics;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class AustinApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(AustinApplication.class.getResource("austin-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Austin");
        stage.setScene(scene);
        stage.show();
    }
}
