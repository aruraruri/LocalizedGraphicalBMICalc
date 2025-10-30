public class Model {
    public static double getBmi(double weight, double height) {
        double heightInM = (height/100);
        return weight/Math.pow(heightInM, 2);
    }
}
