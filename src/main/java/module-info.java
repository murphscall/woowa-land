module com.murphscall.woowaland {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.murphscall.woowaland to javafx.fxml;
    exports com.murphscall.woowaland;
}