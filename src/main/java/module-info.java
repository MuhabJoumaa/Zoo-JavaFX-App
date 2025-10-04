module com.example.thezoo {
    requires javafx.controls;
    requires javafx.fxml;
            
                            
    opens com.example.thezoo to javafx.fxml;
    exports com.example.thezoo;
}