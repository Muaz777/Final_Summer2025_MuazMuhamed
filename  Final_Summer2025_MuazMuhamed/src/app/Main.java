package app;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage stage) {
        EmploymentAppView root = new EmploymentAppView();
        stage.setTitle("Employment Application");
        stage.setScene(new Scene(root.getRoot(), 900, 620));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
