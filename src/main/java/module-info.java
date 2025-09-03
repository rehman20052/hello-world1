module com.example.module2 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.example.module2 to javafx.fxml;
    exports com.example.module2;
}