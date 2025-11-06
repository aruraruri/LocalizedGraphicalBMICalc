import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.net.URL;
import java.util.Locale;
import java.util.ResourceBundle;

public class GUI extends Application {
    private ResourceBundle rb;
    private Stage mainStage;
    private bmiController controller;

    @Override
    public void start(Stage stage) throws Exception {
        mainStage = stage;
        stage.setTitle("Auri Laitinen - BMI laskuri");
        // make default locale US English
        Locale locale = new Locale("en", "US");
        rb = ResourceBundle.getBundle("LanguageBundle", locale);
        reloadScene();
    }

    public void setLanguage(String language, String country) {
        // DEPR OLD FUNCTION to set lang, new in controller
        /*
        System.out.println("Setting language to: " + language + ", " + country);
        Locale locale = new Locale(language, country);
        rb = ResourceBundle.getBundle("LanguageBundle", locale);
        try {
            reloadScene();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
         */
    }

    public void reloadScene() {
        System.out.println("Reloading scene!");
        try {
            URL fxml = GUI.class.getResource("/fxml/bmiCalc.fxml");
            FXMLLoader loader = new FXMLLoader(fxml, rb);

            Scene scene = new Scene(loader.load());
            bmiController controller = loader.getController();
            controller.setGui(this);
            mainStage.setScene(scene);
            mainStage.show();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}
