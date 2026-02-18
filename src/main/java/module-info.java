module com.example.csc311_mod3_homework {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.csc311_mod3_homework to javafx.fxml;
    exports com.example.csc311_mod3_homework;
}