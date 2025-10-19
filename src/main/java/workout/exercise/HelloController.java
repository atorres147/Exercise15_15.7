package workout.exercise;

import javafx.fxml.FXML;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class HelloController {

    @FXML
    private Circle circle;

    @FXML
    protected void onMousePressed() {
        circle.setFill(Color.BLACK);
    }

    @FXML
    protected void onMouseReleased() {
        circle.setFill(Color.WHITE);
    }
}

