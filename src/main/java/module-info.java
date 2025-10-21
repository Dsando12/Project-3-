module com.example.cryptomanagerrr {
    requires javafx.controls;
    requires javafx.fxml;
    requires junit;
    requires java.xml;


    opens com.example.cryptomanagerrr to javafx.fxml;
    exports com.example.cryptomanagerrr;
}