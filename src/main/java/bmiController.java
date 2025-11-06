import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.text.DecimalFormat;
import java.util.Locale;
import java.util.Map;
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
    @FXML
    private Label weightLabel;
    @FXML
    private Label heightLabel;

    private GUI gui;

    private Map<String, String> localizedStrings;

    @FXML
    public void initialize() {
        constructLanguageOptions();
        // bind combo box selections to gui language switch and scene reload
        langselComboBox.setOnAction(event -> {
            String selectedLang = langselComboBox.getSelectionModel().getSelectedItem();
            if (selectedLang.equals("English")) {
                setLanguage(new Locale("en" ,"US"));
            } else if (selectedLang.equals("French")) {
                setLanguage(new Locale("fr" ,"FR"));
            } else if (selectedLang.equals("Urdu")) {
                setLanguage(new Locale("ur" ,"PK"));
            } else if (selectedLang.equals("Vietnamese")) {
                setLanguage(new Locale("vi" ,"VI"));
            }
        });
    };

    private void setLanguage(Locale locale) {
        bmiResult.setText("");
        localizedStrings = LocalizationService.getLocalizedStrings(locale);
        weightLabel.setText(localizedStrings.getOrDefault("weight", "Weight"));
        heightLabel.setText(localizedStrings.getOrDefault("height", "Height"));
        calculateBmiButton.setText(localizedStrings.getOrDefault("calculate", "Calculate"));
    }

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
            double weight = Double.parseDouble(weightTextField.getText());
            double height = Double.parseDouble(heightTextField.getText()) / 100.0;
            double bmi = weight / (height * height);
            DecimalFormat df = new DecimalFormat("#0.00");
            bmiResult.setText(localizedStrings.getOrDefault("result", "Your BMI is") + " " + df.format(bmi));
// Save to database
            String language = Locale.getDefault().getLanguage(); // or store current locale
            BMIResultService.saveResult(weight, height, bmi, language);
        } catch (NumberFormatException e) {
            bmiResult.setText(localizedStrings.getOrDefault("invalid", "Invalid input"));
        }
        /*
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
        */
    }

    private void displayErrorLabel() {
        errorLabel.setVisible(true);
    }

    private void hideErrorLabel() {
        errorLabel.setVisible(false);
    }
}
