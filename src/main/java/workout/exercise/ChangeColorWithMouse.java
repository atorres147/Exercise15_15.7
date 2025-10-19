package workout.exercise;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class ChangeColorWithMouse extends Application {
    @Override
    public void start(Stage primaryStage) {
        // Create a circle
        Circle circle = new Circle(150, 100, 50);
        circle.setFill(Color.WHITE);
        circle.setStroke(Color.BLACK);

        // Set up mouse event handlers
        circle.setOnMousePressed(e -> circle.setFill(Color.BLACK));
        circle.setOnMouseReleased(e -> circle.setFill(Color.WHITE));

        // Create the layout and scene
        Pane pane = new Pane(circle);
        Scene scene = new Scene(pane, 300, 200);

        // Set up the stage
        primaryStage.setTitle("Change Color Using Mouse");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
