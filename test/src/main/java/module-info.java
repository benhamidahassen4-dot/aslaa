module org.fsb.test {
    requires javafx.controls;
    requires javafx.fxml;

    opens org.fsb.test to javafx.fxml;
    exports org.fsb.test;
}
