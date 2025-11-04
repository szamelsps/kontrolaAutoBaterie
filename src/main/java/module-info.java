module cz.szamel.kontrolaautobaterie {
    requires javafx.controls;
    requires javafx.fxml;


    opens cz.szamel.kontrolaautobaterie to javafx.fxml;
    exports cz.szamel.kontrolaautobaterie;
}