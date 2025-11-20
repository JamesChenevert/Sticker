module com.example.sticker {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.sticker to javafx.fxml;
    exports com.example.sticker;
}