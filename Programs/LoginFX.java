import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class LoginFX extends Application {

    @Override
    public void start(Stage stage) {

        // --- LEFT PANEL (Images) ---
        VBox leftPanel = new VBox(20);
        leftPanel.setPadding(new Insets(30, 20, 30, 40));
        leftPanel.setStyle("-fx-background-color: white;");

        ImageView topImage;
        try {
            Image img1 = new Image("file:drawables/31817.jpg");
            topImage = new ImageView(img1);
            topImage.setFitWidth(300);
            topImage.setFitHeight(180);
        } catch (Exception e) {
            topImage = new ImageView();
        }

        ImageView oracleImage;
        try {
            Image img2 = new Image("file:drawables/oracle.png");
            oracleImage = new ImageView(img2);
            oracleImage.setFitWidth(250);
            oracleImage.setFitHeight(100);
        } catch (Exception e) {
            oracleImage = new ImageView();
        }

        leftPanel.getChildren().addAll(topImage, oracleImage);

        // --- RIGHT PANEL (Form) ---
        GridPane form = new GridPane();
        form.setPadding(new Insets(30));
        form.setVgap(10);
        form.setHgap(10);
        form.setStyle("-fx-background-color: white;");

        // Title
        Label title = new Label("MMLT HSM Portal");
        title.setFont(new Font("Arial", 28));
        title.setStyle("-fx-text-fill: #0c3678;");
        form.add(title, 0, 0, 2, 1);

        Label subTitle = new Label("Ciera Tech Services");
        form.add(subTitle, 0, 1, 2, 1);

        Label slogan = new Label("Automate Your WorkFlow");
        slogan.setFont(new Font("Serif", 16));
        form.add(slogan, 0, 2, 2, 1);

        // Fields
        TextField societyField = new TextField("MMLT");
        TextField yearField = new TextField("2026");
        TextField userField = new TextField();
        PasswordField passField = new PasswordField();

        societyField.setStyle("-fx-background-color: #e6ffff;");
        yearField.setStyle("-fx-background-color: #e6ffff;");
        userField.setStyle("-fx-background-color: #e6ffff;");
        passField.setStyle("-fx-background-color: #e6ffff;");

        form.add(new Label("Society Code"), 0, 3);
        form.add(societyField, 1, 3);

        form.add(new Label("Year"), 0, 4);
        form.add(yearField, 1, 4);

        form.add(new Label("User Name"), 0, 5);
        form.add(userField, 1, 5);

        form.add(new Label("Password"), 0, 6);
        form.add(passField, 1, 6);

        // Buttons
        Button submitBtn = new Button("Submit");
        Button cancelBtn = new Button("Cancel");

        submitBtn.setStyle("-fx-background-color: #2c7be5; -fx-text-fill: white;");
        cancelBtn.setStyle("-fx-background-color: #cccccc;");

        HBox btnBox = new HBox(15, submitBtn, cancelBtn);
        btnBox.setAlignment(Pos.CENTER);
        form.add(btnBox, 0, 7, 2, 1);

        // --- VALIDATION + LOGIN ---
        submitBtn.setOnAction(e -> {

            String society = societyField.getText();
            String year = yearField.getText();
            String username = userField.getText();
            String password = passField.getText();

            if (!ValidationLP.isValidSocietyCode(society)) {
                showAlert("Invalid Society Code");
                return;
            }

            if (!ValidationLP.isValidYear(year)) {
                showAlert("Invalid Year");
                return;
            }

            if (!ValidationLP.isValidUsername(username)) {
                showAlert("Invalid Username");
                return;
            }

            if (!ValidationLP.isValidPassword(password)) {
                showAlert("Invalid Password");
                return;
            }

            if (username.equals("Prem") && password.equals("1234")) {
                showAlert("Login Successful ✅");
            } else {
                showAlert("Invalid Username or Password ❌");
            }
        });

        // Layout
        HBox root = new HBox();
        root.getChildren().addAll(leftPanel, form);

        Scene scene = new Scene(root, 700, 450);

        stage.setTitle("Ciera Tech Services");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(msg);
        alert.show();
    }

    public static void main(String[] args) {
        launch();
    }
}