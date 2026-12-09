module com.mycompany.javafxeje {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.mycompany.javafxeje to javafx.fxml;
    opens Controller to javafx.fxml;
    exports com.mycompany.javafxeje;
}
