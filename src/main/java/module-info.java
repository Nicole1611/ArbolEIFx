module com.mycompany.arbolbinarioeifx {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.mycompany.arbolbinarioeifx.controller to javafx.fxml;
    exports com.mycompany.arbolbinarioeifx;
    exports com.mycompany.arbolbinarioeifx.controller;
    exports com.mycompany.arbolbinarioeifx.view;
    exports com.mycompany.arbolbinarioeifx.model;
    
}
