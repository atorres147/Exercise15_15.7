module workout.exercise {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens workout.exercise to javafx.fxml;
    exports workout.exercise;
}