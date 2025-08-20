package controller;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;

public class RoomBookingController {

    @FXML
    private Button btnBookNow;

    @FXML
    private Button btnClearForm;

    @FXML
    void btnBooking(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Booking Success");
        alert.setHeaderText(null);
        alert.setContentText("Your room has been booked!");
        alert.show();

    }

    @FXML
    void btnClear(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Form Cleared");
        alert.setHeaderText(null);
        alert.setContentText("The form has been cleared.");
        alert.show();
    }

}

