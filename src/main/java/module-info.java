module com.cinthiasystems.lineas1 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.cinthiasystems.lineas1 to javafx.fxml;
    exports com.cinthiasystems.lineas1;
    exports com.cinthiasystems.lineas1.controller;
    opens com.cinthiasystems.lineas1.controller to javafx.fxml;
}