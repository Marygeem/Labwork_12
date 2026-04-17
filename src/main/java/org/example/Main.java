
package org.example;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Main extends Application{

    @Override
    public void start(Stage stage) throws Exception{
        showLoginScreen(stage);
    }

    void showLoginScreen(Stage stage) {
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20,20,20,20));

        Label usernamelabel = new Label("Username: ");
        TextField username = new TextField();

        Label passwordlabel = new Label("Password: ");
        PasswordField password = new PasswordField();

        Label errorLabel = new Label("");
        errorLabel.setStyle("-fx-text-fill: red;");

        grid.add(usernamelabel, 0, 0);
        grid.add(username, 1, 0);
        grid.add(passwordlabel, 0, 1);
        grid.add(password, 1, 1);

        Button loginButton = new Button("Login");
        Button registerButton = new Button("Register");

        grid.add(loginButton, 0, 2);
        grid.add(registerButton, 1, 2);
        grid.add(errorLabel, 1, 3);

        loginButton.setOnAction(e -> {
            String enteredUsername = username.getText();
            String enteredPassword = password.getText();

            if (checklogins(enteredUsername, enteredPassword)) {
                showWelcomeScreen(stage, enteredUsername);
            } else {
                errorLabel.setText("Incorrect username or password!");
            }
        });

        registerButton.setOnAction(e -> showRegisterScreen(stage));

        Scene loginScene = new Scene(grid, 300, 220);
        stage.setTitle("Login");
        stage.setScene(loginScene);
        stage.show();
    }

    void showWelcomeScreen(Stage stage, String username) {
        VBox vbox = new VBox(20);
        vbox.setPadding(new Insets(40));
        vbox.setAlignment(Pos.CENTER);

        Label welcomeLabel = new Label("Welcome, " + username + "!");
        welcomeLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        Button logoutButton = new Button("Log Out");
        logoutButton.setOnAction(e -> showLoginScreen(stage));

        vbox.getChildren().addAll(welcomeLabel, logoutButton);

        Scene welcomeScene = new Scene(vbox, 300, 200);
        stage.setTitle("Welcome");
        stage.setScene(welcomeScene);
    }

    void showRegisterScreen(Stage stage) {
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));

        Label userLabel = new Label("Username:");
        TextField username = new TextField();
        Label emailLabel = new Label("Email:");
        TextField email = new TextField();
        Label passLabel = new Label("Password:");
        PasswordField password = new PasswordField();
        Label confirmLabel = new Label("Confirm Password:");
        PasswordField confirmPassword = new PasswordField();
        Label messageLabel = new Label("");
        messageLabel.setStyle("-fx-text-fill: red;");

        grid.add(userLabel, 0, 0);
        grid.add(username, 1, 0);
        grid.add(emailLabel, 0, 1);
        grid.add(email, 1, 1);
        grid.add(passLabel, 0, 2);
        grid.add(password, 1, 2);
        grid.add(confirmLabel, 0, 3);
        grid.add(confirmPassword, 1, 3);

        Button registerButton = new Button("Register");
        Button backButton = new Button("Back to Login");

        grid.add(registerButton, 1, 4);
        grid.add(backButton, 0, 4);
        grid.add(messageLabel, 1, 5);

        registerButton.setOnAction(e -> {
            String u = username.getText();
            String em = email.getText();
            String p = password.getText();
            String cp = confirmPassword.getText();

            if (u.isEmpty() || em.isEmpty() || p.isEmpty() || cp.isEmpty()) {
                messageLabel.setText("All fields must be filled!");
            } else if (!p.equals(cp)) {
                messageLabel.setText("Passwords do not match!");
            } else if (userExists(u, em)) {
                messageLabel.setText("Username or email already exists!");
            } else {
                saveUser(u, p, em);
                messageLabel.setStyle("-fx-text-fill: green;");
                messageLabel.setText("Registered! Go back to login.");
            }
        });

        backButton.setOnAction(e -> showLoginScreen(stage));

        Scene registerScene = new Scene(grid, 350, 280);
        stage.setTitle("Register");
        stage.setScene(registerScene);
    }

    boolean checklogins(String enteredUsername, String enteredPassword) {
        try (BufferedReader reader = new BufferedReader(new FileReader("users.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts[0].equals(enteredUsername) && parts[1].equals(enteredPassword)) {
                    return true;
                }
            }
        } catch (IOException e) {
            System.out.println("users.txt not found!");
        }
        return false;
    }

    boolean userExists(String username, String email) {
        try (BufferedReader reader = new BufferedReader(new FileReader("users.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts[0].equals(username) || parts[2].equals(email)) {
                    return true;
                }
            }
        } catch (IOException e) {
            System.out.println("users.txt not found!");
        }
        return false;
    }

    void saveUser(String username, String password, String email) {
        try (java.io.FileWriter fw = new java.io.FileWriter("users.txt", true)) {
            fw.write(username + "," + password + "," + email + "\n");
        } catch (IOException e) {
            System.out.println("Could not save user!");
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}