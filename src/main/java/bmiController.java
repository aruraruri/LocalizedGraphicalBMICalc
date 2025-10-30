import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.regex.Pattern;

public class bmiController {
    @FXML
    private Label bmiResult;
    @FXML
    private Button calculateBmiButton;
    @FXML
    private ComboBox<String> langselComboBox;
    @FXML
    private TextField weightTextField;
    @FXML
    private TextField heightTextField;
    @FXML
    private Label errorLabel;

    private GUI gui;

    @FXML
    public void initialize() {
        constructLanguageOptions();
        // bind combo box selections to gui language switch and scene reload
        langselComboBox.setOnAction(event -> {
            String selectedLang = langselComboBox.getSelectionModel().getSelectedItem();
            if (selectedLang.equals("English")) {
                gui.setLanguage("en", "US");
            } else if (selectedLang.equals("French")) {
                gui.setLanguage("fr", "FR");
            } else if (selectedLang.equals("Urdu")) {
                gui.setLanguage("ur", "PK");
            } else if (selectedLang.equals("Vietnamese")) {
                gui.setLanguage("vi", "VI");
            }
        });
    };

    public void setGui(GUI gui) {
        this.gui = gui;
    }

    public bmiController() {

    }

    public void constructLanguageOptions() {
        langselComboBox.getItems().clear();
        langselComboBox.getItems().add("English");
        langselComboBox.getItems().add("French");
        langselComboBox.getItems().add("Urdu");
        langselComboBox.getItems().add("Vietnamese");
    }

    public void calculateBmi() {
        try {
            Integer.parseInt(weightTextField.getText());
        } catch (NumberFormatException e) {
            displayErrorLabel();
            throw new RuntimeException(e);
        }

        try {
            Integer.parseInt(heightTextField.getText());
        } catch (NumberFormatException e) {
            displayErrorLabel();
            throw new RuntimeException(e);
        }

        hideErrorLabel();

        if (!weightTextField.getText().isEmpty() && !heightTextField.getText().isEmpty()) {
            double bmi = Model.getBmi(Double.parseDouble(weightTextField.getText()), Double.parseDouble(heightTextField.getText()));
            // format calculated bmi
            String formattedString = String.format("%.2f", bmi);
            bmiResult.setText(formattedString);
        }
    }

    private void displayErrorLabel() {
        errorLabel.setVisible(true);
    }

    private void hideErrorLabel() {
        errorLabel.setVisible(false);
    }
}
