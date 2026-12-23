module com.mycompany.javafxeje {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.net.http;
    requires com.google.gson;

    opens com.mycompany.javafxeje to javafx.fxml;
    opens Controller to javafx.fxml;
    exports com.mycompany.javafxeje;
}
