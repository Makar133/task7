package com.electricengineering.controllers;

import com.electricengineering.App;
import com.electricengineering.Database;
import com.electricengineering.utils.AlertUtils;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class RegisterController {
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private PasswordField confirmPasswordField;

    @FXML
    private void handleRegister() {
        String username = usernameField.getText();
        String password = passwordField.getText();
        String confirmPassword = confirmPasswordField.getText();

        if (username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            AlertUtils.showErrorAlert("Ошибка", "Заполните все поля");
            return;
        }

        if (!password.equals(confirmPassword)) {
            AlertUtils.showErrorAlert("Ошибка", "Пароли не совпадают");
            return;
        }

        if (password.length() < 6) {
            AlertUtils.showErrorAlert("Ошибка", "Длина пароля должна составлять не менее 6 символов");
            return;
        }

        Database db = Database.getInstance();
        if (db.userExists(username)) {
            AlertUtils.showErrorAlert("Ошибка", "Имя пользователя уже существует");
            return;
        }

        if (db.registerUser(username, password, "USER")) {
            AlertUtils.showInfoAlert("Успех", "Регистрация прошла успешно. Пожалуйста, войдите в систему.");
            App.loadScene("login.fxml", "Электронный калькулятор - Вход");
        } else {
            AlertUtils.showErrorAlert("Ошибка", "Не удалось выполнить регистрацию");
        }
    }

    @FXML
    private void handleLoginRedirect() {
        App.loadScene("login.fxml", "Электронный калькулятор - Вход");
    }
}