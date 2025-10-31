module com.example.finalapplication {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.finalapplication to javafx.fxml;
    exports com.example.finalapplication;
}