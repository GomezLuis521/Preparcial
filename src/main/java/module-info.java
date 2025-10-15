module org.example.preparcial2 {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.preparcial2.ViewController to javafx.fxml;
    exports org.example.preparcial2;
}