package controllers;

import javafx.animation.FadeTransition;
import javafx.animation.ParallelTransition;
import javafx.animation.PauseTransition;
import javafx.animation.SequentialTransition;
import javafx.animation.TranslateTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;

public class Login_Page_Controller {

    public Button btnSignIn;
    public TextField txtUsername;
    public PasswordField txtPassword;

    @FXML
    private AnchorPane rootPane;

    Stage dashboardStage = new Stage();

    @FXML
    private void initialize() {
        int delay = 0;

        for (Node node : rootPane.getChildren()) {
            node.setOpacity(0);

            FadeTransition fade = new FadeTransition(
                    Duration.millis(600), node
            );
            fade.setFromValue(0);
            fade.setToValue(1);

            TranslateTransition slide = new TranslateTransition(
                    Duration.millis(600), node
            );
            slide.setFromY(20);
            slide.setToY(0);

            ParallelTransition animation =
                    new ParallelTransition(fade, slide);

            SequentialTransition sequence =
                    new SequentialTransition(
                            new PauseTransition(Duration.millis(delay)),
                            animation
                    );

            sequence.play();

            delay += 100;
        }
    }

    public void btnSignInOnAction(ActionEvent actionEvent) {
        if (txtUsername.getText().equals("admin")
                && txtPassword.getText().equals("admin123")) {

            try {
                dashboardStage.setScene(
                        new Scene(
                                FXMLLoader.load(
                                        getClass().getResource(
                                                "/view/dashboard.fxml"
                                        )
                                )
                        )
                );

            } catch (IOException e) {
                throw new RuntimeException(e);
            }

            dashboardStage.show();
        }
    }

    public void txtUserNameonAction(ActionEvent actionEvent) {
        btnSignInOnAction(actionEvent);
    }

    public void txtPasswordonAction(ActionEvent actionEvent) {
        btnSignInOnAction(actionEvent);
    }
}