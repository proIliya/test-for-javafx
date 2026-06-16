module com.example.javafx_test {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.ikonli.javafx;
    requires com.almasb.fxgl.all;
    requires java.desktop;

    opens com.example.javafx_test to javafx.fxml;
    exports com.example.javafx_test;
}